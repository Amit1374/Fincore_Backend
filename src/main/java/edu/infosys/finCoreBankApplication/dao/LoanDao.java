package edu.infosys.finCoreBankApplication.dao;

import java.util.List;

import edu.infosys.finCoreBankApplication.bean.Loan;

public interface LoanDao {

    public void addLoan(Loan loan);

    public Loan getLoanById(Long loanId);

    public List<Loan> getAllLoans();

    public List<Loan> getLoansByCustomerId(Long customerId);

    public List<Loan> getLoansByStatus(String status);

    public Long getMaxLoanId();

    public void deleteLoanById(Long loanId);

}
