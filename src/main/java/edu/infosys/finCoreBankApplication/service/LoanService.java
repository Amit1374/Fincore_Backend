package edu.infosys.finCoreBankApplication.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.infosys.finCoreBankApplication.bean.Account;
import edu.infosys.finCoreBankApplication.bean.Customer;
import edu.infosys.finCoreBankApplication.bean.Loan;
import edu.infosys.finCoreBankApplication.dao.AccountDao;
import edu.infosys.finCoreBankApplication.dao.CustomerDao;
import edu.infosys.finCoreBankApplication.dao.LoanDao;

@Service
public class LoanService {

    @Autowired
    private LoanDao loanDao;

    @Autowired
    private AccountService accountService;

    @Autowired
    private AccountDao accountDao;

    @Autowired
    private CustomerDao customerDao;

    @Autowired
    private BankUserService bankUserService;

    public Long generateLoanId() {
        Long value = loanDao.getMaxLoanId();
        if (value == null) {
            value = 5000001L;
        } else {
            value = value + 1;
        }
        return value;
    }

    public void applyLoan(Loan loan) {
        if (loan.getLoanId() == null || loan.getLoanId() == 0) {
            loan.setLoanId(generateLoanId());
        }
        loan.setStatus("PENDING");
        if (loan.getLoanDate() == null || loan.getLoanDate().isEmpty()) {
            loan.setLoanDate(LocalDate.now().toString());
        }
        loanDao.addLoan(loan);
    }

    public List<Loan> getLoansByCustomerId() {
        String userId = bankUserService.getUserId();
        if (userId == null && SecurityContextHolder.getContext().getAuthentication() != null) {
            userId = SecurityContextHolder.getContext().getAuthentication().getName();
        }
        if (userId == null) {
            return loanDao.getAllLoans();
        }
        Customer customer = customerDao.getCustomerByUsername(userId);
        if (customer == null) {
            return loanDao.getAllLoans();
        }
        return loanDao.getLoansByCustomerId(customer.getCustomerId());
    }

    public List<Loan> getLoansByCustomerId(Long customerId) {
        return loanDao.getLoansByCustomerId(customerId);
    }

    public List<Loan> getPendingLoans() {
        return loanDao.getLoansByStatus("PENDING");
    }

    public List<Loan> getAllLoans() {
        return loanDao.getAllLoans();
    }

    public Loan getLoanById(Long loanId) {
        return loanDao.getLoanById(loanId);
    }

    @Transactional(rollbackFor = Exception.class)
    public Integer approveLoan(Long loanId) {
        Loan loan = loanDao.getLoanById(loanId);
        if (loan == null) {
            return 2; // Loan not found
        }
        if (!"PENDING".equalsIgnoreCase(loan.getStatus())) {
            return 3; // Already processed
        }

        loan.setStatus("APPROVED");

        // Create Linked Loan Account automatically
        Long newAccountNo = accountService.generateAccountNumber();
        Account loanAccount = new Account(newAccountNo, loan.getCustomerId(),
                "LOAN - " + loan.getLoanType(), loan.getLoanAmount(), "ACTIVE",
                LocalDate.now().toString());
        accountDao.addAccount(loanAccount);

        loan.setLinkedAccountNumber(newAccountNo);
        loanDao.addLoan(loan);

        return 1; // Approved & Account created
    }

    @Transactional(rollbackFor = Exception.class)
    public Integer rejectLoan(Long loanId, String remarks) {
        Loan loan = loanDao.getLoanById(loanId);
        if (loan == null) {
            return 2;
        }
        loan.setStatus("REJECTED");
        if (remarks != null && !remarks.isEmpty()) {
            loan.setRemarks(remarks);
        }
        loanDao.addLoan(loan);
        return 1;
    }

}
