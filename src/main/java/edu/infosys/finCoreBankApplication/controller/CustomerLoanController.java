package edu.infosys.finCoreBankApplication.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import edu.infosys.finCoreBankApplication.bean.Account;
import edu.infosys.finCoreBankApplication.bean.CustomerLoan;
import edu.infosys.finCoreBankApplication.service.CustomerLoanService;
import edu.infosys.finCoreBankApplication.dao.AccountDao;

@RestController
@CrossOrigin(origins = "http://localhost:3737", allowCredentials = "true")
public class CustomerLoanController {

    private final CustomerLoanService customerLoanService;
    private final AccountDao accountDao;

    public CustomerLoanController(CustomerLoanService customerLoanService, AccountDao accountDao) {
        this.customerLoanService = customerLoanService;
        this.accountDao = accountDao;
    }

    // Admin APIs
    @GetMapping("/api/admin/customer-loans")
    public ResponseEntity<List<CustomerLoan>> getAppliedLoans() {
        return ResponseEntity.ok(customerLoanService.getAllCustomerLoans());
    }

    @PutMapping("/api/admin/customer-loans/{id}/approve")
    public ResponseEntity<CustomerLoan> approveLoan(@PathVariable("id") String id) {
        return ResponseEntity.ok(customerLoanService.approveLoan(id));
    }

    @PutMapping("/api/admin/customer-loans/{id}/reject")
    public ResponseEntity<CustomerLoan> rejectLoan(@PathVariable("id") String id) {
        return ResponseEntity.ok(customerLoanService.rejectLoan(id));
    }

    // New API endpoints as per spec
    @GetMapping("/api/customer-loans/requests")
    public ResponseEntity<List<CustomerLoan>> getAllLoanRequests() {
        return ResponseEntity.ok(customerLoanService.getAllCustomerLoans());
    }

    @GetMapping("/api/customer-loans/requests/{id}")
    public ResponseEntity<CustomerLoan> getLoanRequestById(@PathVariable("id") String id) {
        CustomerLoan cl = customerLoanService.getLoanById(id);
        if (cl == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cl);
    }

    @PutMapping("/api/customer-loans/requests/{id}/approve")
    public ResponseEntity<CustomerLoan> approveLoanRequest(@PathVariable("id") String id) {
        return ResponseEntity.ok(customerLoanService.approveLoan(id));
    }

    @PutMapping("/api/customer-loans/requests/{id}/reject")
    public ResponseEntity<CustomerLoan> rejectLoanRequest(@PathVariable("id") String id) {
        return ResponseEntity.ok(customerLoanService.rejectLoan(id));
    }

    // Spec API for customer specific accounts and loans
    @GetMapping("/api/customers/{customerId}/accounts")
    public ResponseEntity<List<Account>> getCustomerAccounts(@PathVariable("customerId") Long customerId) {
        return ResponseEntity.ok(accountDao.getAccountsByCustomerId(customerId));
    }

    @GetMapping("/api/customers/{customerId}/loans")
    public ResponseEntity<List<CustomerLoan>> getCustomerLoansByCustId(@PathVariable("customerId") Long customerId) {
        List<CustomerLoan> allLoans = customerLoanService.getAllCustomerLoans();
        List<CustomerLoan> customerLoans = allLoans.stream()
            .filter(cl -> customerId.equals(cl.getCustomerId()))
            .toList();
        return ResponseEntity.ok(customerLoans);
    }

    // Customer APIs
    @PostMapping("/api/customer/loans/apply")
    public ResponseEntity<CustomerLoan> applyForLoan(@RequestBody CustomerLoan request) {
        return ResponseEntity.ok(customerLoanService.applyForLoan(request));
    }

    @GetMapping("/api/customer/my-loans")
    public ResponseEntity<List<CustomerLoan>> getMyLoanApplications() {
        return ResponseEntity.ok(customerLoanService.getMyLoanApplications());
    }

    // Legacy support for any existing fincore routes
    @GetMapping("/fincore/loans/customer")
    public List<CustomerLoan> getMyLoanApplicationsLegacy() {
        return customerLoanService.getMyLoanApplications();
    }

    @GetMapping("/fincore/customer-loan/customer/{customerId}")
    public ResponseEntity<List<CustomerLoan>> getCustomerLoansLegacyByCustId(@PathVariable("customerId") Long customerId) {
        return getCustomerLoansByCustId(customerId);
    }
}
