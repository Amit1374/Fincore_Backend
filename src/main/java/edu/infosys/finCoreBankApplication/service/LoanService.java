package edu.infosys.finCoreBankApplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.infosys.finCoreBankApplication.bean.Loan;
import edu.infosys.finCoreBankApplication.dao.LoanDao;

@Service
public class LoanService {

    @Autowired
    private LoanDao loanDao;

    public String generateLoanId() {

        Long value = loanDao.getMaxLoanId();

        if (value == null)
            value = 1000001L;
        else
            value = value + 1;

        String newId = "L" + value;

        return newId;
    }

    public Loan setLoan(Loan loan) {
        if (loan.getTotalTenure() != null) {
            int totalTenure = loan.getTotalTenure() * 12;
            loan.setTotalTenure(totalTenure);
        }
        return loan;
    }

    public Loan addLoan(Loan loan) {
        loan.setLoanId(generateLoanId());
        Loan configuredLoan = setLoan(loan);
        loanDao.addLoan(configuredLoan);
        return configuredLoan;
    }

    public List<Loan> getAllLoans() {
        return loanDao.getLoanChart(); // using getLoanChart which maps to findAll
    }

    public Loan getLoanById(String id) {
        return loanDao.getLoanById(id);
    }

    public void deleteLoan(String id) {
        loanDao.deleteLoanById(id);
    }
}