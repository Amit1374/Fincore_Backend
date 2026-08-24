package edu.infosys.finCoreBankApplication.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import edu.infosys.finCoreBankApplication.bean.Loan;
import edu.infosys.finCoreBankApplication.service.LoanService;

@RestController
@CrossOrigin(origins = "http://localhost:3737", allowCredentials = "true")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    // Admin APIs
    @PostMapping("/api/admin/loans")
    public ResponseEntity<Loan> addLoan(@RequestBody Loan requestDto) {
        Loan created = loanService.addLoan(requestDto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/api/admin/loans")
    public ResponseEntity<List<Loan>> getAllLoansAdmin() {
        return ResponseEntity.ok(loanService.getAllLoans());
    }

    @DeleteMapping("/api/admin/loans/{id}")
    public ResponseEntity<Void> deleteLoan(@PathVariable("id") String id) {
        loanService.deleteLoan(id);
        return ResponseEntity.ok().build();
    }

    // Customer APIs
    @GetMapping("/api/customer/loans")
    public ResponseEntity<List<Loan>> getAvailableLoansCustomer() {
        return ResponseEntity.ok(loanService.getAllLoans());
    }

    @GetMapping("/api/customer/loans/{id}")
    public ResponseEntity<Loan> getLoanByIdCustomer(@PathVariable("id") String id) {
        Loan loan = loanService.getLoanById(id);
        if (loan != null) {
            return ResponseEntity.ok(loan);
        }
        return ResponseEntity.notFound().build();
    }

    // Legacy support for any existing fincore calls
    @GetMapping("/fincore/loans")
    public List<Loan> getAllLoansLegacy() {
        return loanService.getAllLoans();
    }
}
