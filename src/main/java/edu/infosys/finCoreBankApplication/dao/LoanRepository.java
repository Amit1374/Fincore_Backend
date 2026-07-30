package edu.infosys.finCoreBankApplication.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import edu.infosys.finCoreBankApplication.bean.Loan;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    @Query("SELECT MAX(l.loanId) FROM Loan l")
    public Long getMaxLoanId();

    @Query("SELECT l FROM Loan l WHERE l.customerId = ?1")
    public List<Loan> getLoansByCustomerId(Long customerId);

    @Query("SELECT l FROM Loan l WHERE l.status = ?1")
    public List<Loan> getLoansByStatus(String status);

}
