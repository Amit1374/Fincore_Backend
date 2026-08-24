package edu.infosys.finCoreBankApplication.dao;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import edu.infosys.finCoreBankApplication.bean.Loan;

@Repository
public class LoanDaoImpl implements LoanDao {

    @Autowired
    private LoanRepository loanRepository;

    @Override
    public void addLoan(Loan loan) {
        loanRepository.save(loan);
    }

    @Override
    public Loan getLoanById(String loanId) {
        return loanRepository.findById(loanId).orElse(null);
    }

    @Override
    public List<Loan> getLoanChart() {
        return loanRepository.findAll();
    }

    @Override
    public void deleteLoanById(String loanId) {
        loanRepository.deleteById(loanId);
    }

    @Override
    public Long getMaxLoanId() {
        return loanRepository.getMaxLoanId();
    }

    @Override
    public List<String> getLoanIdList() {
        return loanRepository.findAll().stream().map(Loan::getLoanId).collect(Collectors.toList());
    }
}
