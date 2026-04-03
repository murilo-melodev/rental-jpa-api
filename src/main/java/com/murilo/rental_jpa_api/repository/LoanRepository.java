package com.murilo.rental_jpa_api.repository;

import com.murilo.rental_jpa_api.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan,String> {
}
