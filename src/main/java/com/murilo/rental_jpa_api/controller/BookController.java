package com.murilo.rental_jpa_api.controller;

import com.murilo.rental_jpa_api.model.Book;
import com.murilo.rental_jpa_api.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<Book> getBooks() {
        return bookService.listAllBooks();
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable String id) {
        return bookService.findBookById(id);
    }

    @PostMapping
    public Book createBook(@RequestBody Book book) {
        return bookService.registerBook(book);
    }
}
