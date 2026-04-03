package com.murilo.rental_jpa_api.controller;


import com.murilo.rental_jpa_api.model.Loan;
import com.murilo.rental_jpa_api.model.LoanRequest;
import com.murilo.rental_jpa_api.service.LoanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/loans")
@RestController
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @GetMapping
    public List<Loan> findAllLoans() {
        return loanService.listAllLoans();
    }

    @GetMapping("/{id}")
    public Loan findLoanById(@PathVariable String id) {
        return loanService.findLoanById(id);
    }

    @PostMapping
    public Loan registerLoan(@RequestBody LoanRequest request) {
        return loanService.registerLoan(request.getNameClient(), request.getStartDate(),
                                        request.getEndDate(),request.getBookId());
    }
}
