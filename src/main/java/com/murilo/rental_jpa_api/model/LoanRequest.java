package com.murilo.rental_jpa_api.model;

import java.time.LocalDate;

public class LoanRequest {

    private String nameClient;
    private LocalDate startDate;
    private  LocalDate endDate;
    private String bookId;

    public LoanRequest() {}

    public LoanRequest(String nameClient, LocalDate startDate, LocalDate endDate, String bookId) {
        this.nameClient = nameClient;
        this.startDate = startDate;
        this.endDate = endDate;
        this.bookId = bookId;
    }

    public String getNameClient() {
        return nameClient;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public String getBookId() {
        return bookId;
    }
}
