package com.example.springcourse.services;

import com.example.springcourse.models.Book;
import com.example.springcourse.models.Person;
import com.example.springcourse.repositories.BooksRepository;
import com.example.springcourse.repositories.PeopleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class BookService {

    private final BooksRepository booksRepository;

    @Autowired
    public BookService(BooksRepository booksRepository) {
        this.booksRepository = booksRepository;
    }

    public List<Book> findAll() {
        return booksRepository.findAll();
    }

    public List<Book> findAll(int page, int bookPerPage, boolean flag) {
        if (flag) {
            return booksRepository.findAll(PageRequest.of(page, bookPerPage, Sort.by("year"))).getContent();
        } else {
            return booksRepository.findAll(PageRequest.of(page, bookPerPage)).getContent();
        }
    }

    public List<Book> sortByYear() {
        return booksRepository.findAll(Sort.by("year"));
    }

    public Book findBookStartingWith(String startName) {
        return booksRepository.findByNameStartingWith(startName).stream().findAny().orElse(null);
    }

    public Book findById(int id) {
        return booksRepository.findById(id).orElse(null);
    }

    @Transactional
    public void save(Book book) {
        booksRepository.save(book);
    }

    @Transactional
    public void update(int id, Book updatedBook) {
        updatedBook.setId(id);
        booksRepository.save(updatedBook);
    }

    @Transactional
    public void delete(int id) {
        booksRepository.deleteById(id);
    }

    @Transactional
    public void assignBookForPerson(Person person, int id) {
        Book book = booksRepository.findById(id).orElse(null);
        book.setPerson(person);
        book.setDaysOfUse(new Date());
        booksRepository.save(book);
    }

    @Transactional
    public void freeBookForPerson(int id) {
        Book book = booksRepository.findById(id).orElse(null);
        book.setPerson(null);
        booksRepository.save(book);
    }

    public Person getOwnerBook(int id) {
        return booksRepository.findPersonByBookId(id).orElse(null);
    }

    public List<Book> getBooksByPersonId(int id) {
        findExpiredBook(id);

        return booksRepository.findByPersonId(id);
    }

    @Transactional
    private void findExpiredBook(int id) {
        Date date = new Date();
        List<Book> books = booksRepository.findByPersonId(id);
        for (Book book : books) {
            long time = (date.getTime() - book.getDaysOfUse().getTime()) / (1000 * 60 * 60 * 24);
            if (time > 10)
                book.setExpiration(true);
            else
                book.setExpiration(false);
        }
    }
}
