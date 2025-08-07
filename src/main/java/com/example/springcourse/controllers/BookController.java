package com.example.springcourse.controllers;

import com.example.springcourse.models.Book;
import com.example.springcourse.models.Person;
import com.example.springcourse.services.BookService;
import com.example.springcourse.services.PeopleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final PeopleService peopleService;

    @Autowired
    public BookController(BookService bookService, PeopleService peopleService) {
        this.bookService = bookService;
        this.peopleService = peopleService;
    }

    @GetMapping()
    public String index(@RequestParam(value = "sort_by_year", required = false) boolean flag, Model model) {
        if (flag) {
            model.addAttribute("books", bookService.sortByYear());
        } else {
            model.addAttribute("books", bookService.findAll());
        }
        return "books/index";
    }

    @GetMapping(params = {"page", "books_per_page"})
    public String index(
            @RequestParam(value = "page") int page,
            @RequestParam(value = "books_per_page") int booksPerPage,
            @RequestParam(value = "sort_by_year", required = false) boolean flag,
                        Model model) {
        model.addAttribute("books", bookService.findAll(page, booksPerPage, flag));

        return "books/index";
    }

    @GetMapping("/new")
    public String newBook(@ModelAttribute("book") Book book) {
        return "books/new";
    }

    @PostMapping()
    public String create(@ModelAttribute("book") @Valid Book book, BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "books/new";

        bookService.save(book);
        return "redirect:/books";
    }

    @GetMapping("/{id}/edit")
    public String edit(Model model, @PathVariable("id") int id) {
        model.addAttribute("book", bookService.findById(id));
        return "books/edit";
    }

    @PatchMapping("/{id}")
    public String update(@ModelAttribute("book") @Valid Book book, @PathVariable("id") int id, BindingResult bindingResult) {
        if (bindingResult.hasErrors())
            return "books/edit";

        bookService.update(id, book);
        return "redirect:/books";
    }

    @GetMapping("/{id}")
    public String show(@PathVariable("id") int id, @ModelAttribute("person") Person person, Model model) {
        model.addAttribute("book", bookService.findById(id));

        if (bookService.getOwnerBook(id) != null) {
            model.addAttribute("owner", bookService.getOwnerBook(id));
        }
        else {
            model.addAttribute("people", peopleService.findAll());
        }

        return "books/show";
    }

    @PatchMapping("/{id}/add")
    public String assignBook(@ModelAttribute("person") Person person, @PathVariable("id") int id) {
        bookService.assignBookForPerson(person, id);

        return "redirect:/books/{id}";
    }

    @PatchMapping("/{id}/free")
    public String freeBook(@PathVariable("id") int id) {
        bookService.freeBookForPerson(id);
        return "redirect:/books/{id}";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable("id") int id) {
        bookService.delete(id);
        return "redirect:/books";
    }

    @GetMapping("/search")
    public String search() {
        return "books/search";
    }

    @PostMapping("/search")
    public String searchBook(Model model, @RequestParam(value = "startName", required = false) String startName) {
        Book book = bookService.findBookStartingWith(startName);

        model.addAttribute("book", book);

        return "books/search";
    }
}
