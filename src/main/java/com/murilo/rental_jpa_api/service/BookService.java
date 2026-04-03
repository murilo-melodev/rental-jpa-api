package com.murilo.rental_jpa_api.service;

import com.murilo.rental_jpa_api.model.Book;
import com.murilo.rental_jpa_api.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> listAllBooks () {
        return bookRepository.findAll();
    }

    public Book findBookById(String id) {
        Optional<Book> book = bookRepository.findById(id);
        if (book.isEmpty()) {
            throw new IllegalArgumentException("Book not found");
        }
        return book.get();
    }

    public Book registerBook(Book book) {
        return bookRepository.save(book);
    }




}
