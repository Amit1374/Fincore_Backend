package edu.infosys.finCoreBankApplication.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import edu.infosys.finCoreBankApplication.bean.Account;

public interface AccountRepository extends JpaRepository <Account ,Long > {

	  @Query("SELECT MAX(a.accountNumber) FROM Account a")
	    public Long getMaxAccountNumber();

	    @Query("SELECT a FROM Account a WHERE a.customerId = ?1")
	    public List<Account> getAccountsByCustomerId(Long customerId);

	    @Query("SELECT a.balance FROM Account a WHERE a.accountNumber = ?1")
	    public Double getBalanceByAccountNumber(Long accountNumber);
	    
	    @Query("Select a from Account a where accountType=?1 ")
		public List<Account> getAccountsByType(String accountType);
	 
}
