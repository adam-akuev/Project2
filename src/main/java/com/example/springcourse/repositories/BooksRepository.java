package com.example.springcourse.repositories;

import com.example.springcourse.models.Book;
import com.example.springcourse.models.Person;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BooksRepository extends JpaRepository<Book, Integer> {
    @Override
    Page<Book> findAll(Pageable pageable);

    @Override
    List<Book> findAll(Sort var1);

    List<Book> findByNameStartingWith(String start);

    @Query("SELECT b.person FROM Book b WHERE b.id = :bookId")
    Optional<Person> findPersonByBookId(@Param("bookId") int bookId);

    List<Book> findByPersonId(int personId);
}
