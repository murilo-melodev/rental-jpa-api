package com.murilo.rental_jpa_api.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String nameClient;
    private LocalDate startDate;
    private LocalDate endDate;
    @ManyToOne
    private Book book;

    public Loan() {}

    public Loan(String nameClient, LocalDate startDate, LocalDate endDate, Book book) {
        this.nameClient = nameClient;
        this.startDate = startDate;
        this.endDate = endDate;
        this.book = book;
    }

    public String getId() {
        return id;
    }

    public String getNameClient() {
        return nameClient;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public Book getBook() {
        return book;
    }
}
