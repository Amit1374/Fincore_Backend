package edu.infosys.finCoreBankApplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import edu.infosys.finCoreBankApplication.bean.Transaction;
import edu.infosys.finCoreBankApplication.dao.TransactionDao;
import edu.infosys.finCoreBankApplication.service.TransactionService;

@RestController
@RequestMapping("/fincore/")
@CrossOrigin(origins = "http://localhost:3737", allowCredentials = "true")
public class TransactionController {

    @Autowired
    private TransactionDao transactionDao;

    @Autowired
    private TransactionService service;

    @PostMapping("/transaction")
    public void addTransaction(@RequestBody Transaction transaction) {
        transaction.setTransactionId(service.generateTransactionNumber());
        transactionDao.addTransaction(transaction);
        service.balanceUpdate(transaction);
    }

    @PutMapping("/transaction")
    public void updateTransaction(@RequestBody Transaction transaction) {
        transactionDao.addTransaction(transaction);
    }

    @GetMapping("/transaction/{transactionId}")
    public Transaction getTransactionById(@PathVariable String transactionId) {
        return transactionDao.getTransactionById(transactionId);
    }

    @GetMapping("/transaction")
    public List<Transaction> getAllTransactions() {
        return transactionDao.getAllTransactions();
    }

    @DeleteMapping("/transaction/{transactionId}")
    public void deleteTransactionById(@PathVariable String transactionId) {
        transactionDao.deleteTranscationById(transactionId);
    }

    @GetMapping("/transaction-info")
    public String generateTransactionNumber() {
        return service.generateTransactionNumber();
    }

    @GetMapping("/transaction-info/customer/{customerId}")
    public List<Transaction> getTransactionByCustomer(@PathVariable Long customerId) {
        return transactionDao.getTransactionIdByCustomer(customerId);
    }

    @GetMapping("/transaction-info/account/{accountNumber}")
    public List<Transaction> getTransactionByAccount(@PathVariable Long accountNumber) {
        return transactionDao.getTransactionIdByAccount(accountNumber);
    }

    @GetMapping("/transaction-info/type/{type}")
    public List<Transaction> getTransactionByType(@PathVariable String type) {
        return transactionDao.getTransactionIdByType(type);
    }
}