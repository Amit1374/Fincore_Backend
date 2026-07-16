package edu.infosys.finCoreBankApplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import edu.infosys.finCoreBankApplication.bean.Account;
import edu.infosys.finCoreBankApplication.dao.AccountDao;
import edu.infosys.finCoreBankApplication.service.AccountService;

@RestController
@RequestMapping("/fincore/")
@CrossOrigin(origins = "http://localhost:3737", allowCredentials = "true")
public class AccountController {

    @Autowired
    private AccountDao accountDao;

    @Autowired
    private AccountService service;
  
    
	@PostMapping("/account")
	public void addAccount(@RequestBody Account account) {
		accountDao.addAccount(account);
	}
	
	@PutMapping("/account")
	public void updateAccount(@RequestBody Account account) {
		accountDao.addAccount(account);
	}
	
	@GetMapping("/account/{accountNumber}")
	public Account getAccountByNumber(@PathVariable Long accountNumber) {
		return accountDao.getAccountByNumber(accountNumber);
	}
 
	@GetMapping("/account")
	public List<Account> getAccounts() {
		// TODO Auto-generated method stub
		return accountDao.getAccounts();
	}
 
	@DeleteMapping("/account/{accountNumber}")
	public void deleteAccountByNumber(@PathVariable Long accountId) {
		accountDao.deleteAccountByNumber(accountId);
	}
 
	@GetMapping("/account-info")
	public Long getMaxAccountNumber() {
		return service.generateAccountNumber();
	}
 
	@GetMapping("/account-info/{customerId}")
	public List<Account> getAccountsByCustomerId(@PathVariable Long customerId) {
		return accountDao.getAccountsByCustomerId(customerId);
	}
	
	@GetMapping("/balance-info/{accountNumber}")
	public Double getBalanceByAccountNumber(@PathVariable Long accountNumber) {
		return accountDao.getBalanceByAccountNumber(accountNumber);
	}

}