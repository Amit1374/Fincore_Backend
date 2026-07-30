package edu.infosys.finCoreBankApplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import edu.infosys.finCoreBankApplication.bean.Loan;
import edu.infosys.finCoreBankApplication.service.LoanService;

@RestController
@RequestMapping("/fincore")
@CrossOrigin(origins = "http://localhost:3737", allowCredentials = "true")
public class LoanController {

    @Autowired
    private LoanService service;

    @PostMapping("/loan/apply")
    public void applyLoan(@RequestBody Loan loan) {
        service.applyLoan(loan);
    }

    @GetMapping("/loan-id")
    public Long generateLoanId() {
        return service.generateLoanId();
    }

    @GetMapping("/loans/customer")
    public List<Loan> getLoansByCustomerId() {
        return service.getLoansByCustomerId();
    }

    @GetMapping("/loans/customer/{customerId}")
    public List<Loan> getLoansByCustomerId(@PathVariable Long customerId) {
        return service.getLoansByCustomerId(customerId);
    }

    @GetMapping("/loans/pending")
    public List<Loan> getPendingLoans() {
        return service.getPendingLoans();
    }

    @GetMapping("/loans")
    public List<Loan> getAllLoans() {
        return service.getAllLoans();
    }

    @GetMapping("/loan/{loanId}")
    public Loan getLoanById(@PathVariable Long loanId) {
        return service.getLoanById(loanId);
    }

    @PutMapping("/loan/approve/{loanId}")
    public Integer approveLoan(@PathVariable Long loanId) {
        return service.approveLoan(loanId);
    }

    @PutMapping("/loan/reject/{loanId}")
    public Integer rejectLoan(@PathVariable Long loanId,
                              @RequestParam(required = false, defaultValue = "Application did not meet criteria") String remarks) {
        return service.rejectLoan(loanId, remarks);
    }

}
