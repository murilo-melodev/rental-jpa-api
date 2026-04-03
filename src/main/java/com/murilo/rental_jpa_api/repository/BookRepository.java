package com.murilo.rental_jpa_api.repository;

import com.murilo.rental_jpa_api.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, String> {
}
