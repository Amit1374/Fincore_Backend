package edu.infosys.finCoreBankApplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.infosys.finCoreBankApplication.bean.Customer;
import edu.infosys.finCoreBankApplication.bean.CustomerLoan;
import edu.infosys.finCoreBankApplication.bean.Loan;
import edu.infosys.finCoreBankApplication.dao.CustomerLoanDao;
import edu.infosys.finCoreBankApplication.dao.LoanDao;
import edu.infosys.finCoreBankApplication.bean.Account;
import edu.infosys.finCoreBankApplication.bean.Transaction;
import edu.infosys.finCoreBankApplication.dao.AccountDao;

@Service
public class CustomerLoanService {

    @Autowired
    private CustomerLoanDao customerLoanDao;

    @Autowired
    private LoanDao loanDao;

    @Autowired
    private CustomerService service;

    @Autowired
    private AccountDao accountDao;

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private AccountService accountService;

    public String generateCustomerLoanId() {
        Long value = customerLoanDao.getMaxCustomerLoanId();

        if (value == null)
            value = 1000001L;
        else
            value = value + 1;

        String newId = "CL" + value;
        return newId;
    }

    public List<CustomerLoan> getAllCustomerLoans() {
        return customerLoanDao.getAllCustomerLoans();
    }

    public CustomerLoan getLoanById(String id) {
        return customerLoanDao.getLoanById(id);
    }

    public CustomerLoan approveLoan(String id) {
        CustomerLoan cl = customerLoanDao.getLoanById(id);
        if (cl != null && !"A".equals(cl.getStatus())) {
            cl.setStatus("A");
            cl.setCompleteDate(java.time.LocalDate.now().toString());
            
            if (cl.getSavingsAccountNumber() != null) {
                Account acc = accountDao.getAccountByNumber(cl.getSavingsAccountNumber());
                if (acc != null) {
                    Double bal = acc.getBalance() == null ? 0.0 : acc.getBalance();
                    acc.setBalance(bal + cl.getLoanAmount());
                    accountDao.addAccount(acc);
                    
                    Transaction t = new Transaction();
                    t.setTransactionId(transactionService.generateTransactionNumber());
                    t.setAccountNumber(acc.getAccountNumber());
                    t.setCustomerId(acc.getCustomerId());
                    t.setTransactionAmount(cl.getLoanAmount());
                    t.setTransactionType("Loan Disbursement");
                    t.setTransactionDate(java.time.LocalDate.now().toString());
                    transactionService.addTransaction(t);
                }
            }
            
            // Create a loan account for the customer to appear on their dashboard
            Account loanAccount = new Account();
            loanAccount.setAccountNumber(accountService.generateAccountNumber());
            loanAccount.setCustomerId(cl.getCustomerId());
            loanAccount.setAccountType("Loan");
            loanAccount.setBalance(0.0); // Starts at 0 for EMI payments
            loanAccount.setStatus("Active");
            loanAccount.setAccountOpenDate(java.time.LocalDate.now().toString());
            accountDao.addAccount(loanAccount);
            
            cl.setPaymentAccountNumber(loanAccount.getAccountNumber());
            
            customerLoanDao.addCustomerLoan(cl);
        }
        return cl;
    }

    public CustomerLoan rejectLoan(String id) {
        CustomerLoan cl = customerLoanDao.getLoanById(id);
        if (cl != null) {
            cl.setStatus("R");
            cl.setCompleteDate(java.time.LocalDate.now().toString());
            customerLoanDao.addCustomerLoan(cl);
        }
        return cl;
    }

    public CustomerLoan applyForLoan(CustomerLoan request) {
        CustomerLoan customerLoan = new CustomerLoan();
        String loanId = request.getLoanId();
        customerLoan.setLoanId(loanId);
        customerLoan.setCustomerLoanId(generateCustomerLoanId());
        
        Customer customer = service.getCustomerByUsername();
        customerLoan.setCustomerId(customer.getCustomerId());
        
        Loan loan = loanDao.getLoanById(loanId);
        
        customerLoan.setLoanAmount(request.getLoanAmount());
        customerLoan.setTotalTenure(request.getTotalTenure());
        customerLoan.setInterestRate(loan.getInterestRate());
        customerLoan.setSavingsAccountNumber(request.getSavingsAccountNumber());
        
        double P = request.getLoanAmount();
        double r = loan.getInterestRate() / 12 / 100;
        int n = request.getTotalTenure();
        
        double emi = (P * r * Math.pow(1 + r, n)) / (Math.pow(1 + r, n) - 1);
        emi = Math.round(emi * 100.0) / 100.0;
        customerLoan.setEmiPayable(emi);
        
        double totalCost = emi * n;
        totalCost = Math.round(totalCost * 100.0) / 100.0;
        customerLoan.setTotalCost(totalCost);
        
        double totalInterest = totalCost - P;
        totalInterest = Math.round(totalInterest * 100.0) / 100.0;
        customerLoan.setTotalInterestPayable(totalInterest);
        
        customerLoan.setAmountPaidTillDate(0.0);
        customerLoan.setPaidTenure(0);
        
        customerLoan.setStatus("P");
        customerLoan.setLoanDate(java.time.LocalDate.now().toString());
        
        customerLoanDao.addCustomerLoan(customerLoan);
        
        return customerLoan;
    }

    public List<CustomerLoan> getMyLoanApplications() {
        Customer customer = service.getCustomerByUsername();
        // Here we just fetch all and filter by customerId manually since we didn't add findByCustomerId
        List<CustomerLoan> allLoans = customerLoanDao.getAllCustomerLoans();
        return allLoans.stream()
                .filter(cl -> cl.getCustomerId().equals(customer.getCustomerId()))
                .toList();
    }
}