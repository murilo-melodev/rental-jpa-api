package com.murilo.rental_jpa_api.service;

import com.murilo.rental_jpa_api.model.Book;
import com.murilo.rental_jpa_api.model.Loan;
import com.murilo.rental_jpa_api.repository.LoanRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final BookService bookService;

    public LoanService(LoanRepository loanRepository, BookService bookService) {
        this.loanRepository = loanRepository;
        this.bookService = bookService;
    }
    public List<Loan> listAllLoans() {
        return loanRepository.findAll();
    }

    public Loan findLoanById(String id) {
        Optional<Loan> loan = loanRepository.findById(id);
        if(loan.isEmpty()) {
            throw new IllegalArgumentException("Loan not found");
        }
        return loan.get();
    }

    public Loan registerLoan(String nameClient, LocalDate startDate, LocalDate endDate,
                             String bookId) {

        if(nameClient.isBlank()) {
            throw new IllegalArgumentException("Client name is required");
        }

        Book book = bookService.findBookById(bookId);
        if(!book.isAvailable()) {
            throw new IllegalArgumentException("Book is not available");
        }

        Loan loan = new Loan(nameClient, startDate, endDate, book);
        loanRepository.save(loan);
        return loan;
    }


}
