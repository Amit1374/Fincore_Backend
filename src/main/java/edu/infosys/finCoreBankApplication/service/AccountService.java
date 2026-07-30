package edu.infosys.finCoreBankApplication.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



import edu.infosys.finCoreBankApplication.bean.Account;
import edu.infosys.finCoreBankApplication.bean.Customer;
import edu.infosys.finCoreBankApplication.dao.AccountDao;
import edu.infosys.finCoreBankApplication.dao.CustomerDao;

@Service
public class AccountService {

    @Autowired
    private AccountDao accountDao;
    @Autowired 
    private  CustomerDao customerDao;
    
    @Autowired
    private BankUserService service;

//    public Long generateAccountNumber() {
//
//        Long value = accountDao.getMaxAccountNumber();
//
//        if (value == null)
//            value = 2000001L;
//        else
//            value = value + 1;
//
//        return value;
//    }
//    
//    
//    public List<Account> getAccountsByCustomerId(){
//		String userId=service.getUserId();
//		Customer customer=customerDao.getCustomerByUsername(userId);
//		return accountDao.getAccountsByCustomerId(customer.getCustomerId());
//	}
//	
// 
//
//    public Account setAccountDetails(Account account) {
//
//        account.setAccountNumber(generateAccountNumber());
//        account.setBalance(0.0);
//        account.setStatus("ACTIVE");
//
//        return account;
//    }
//    
//    public List<Long> getAccountIdsByCustomerId(){
// 	   List<Account> accountList=getAccountsByCustomerId();
// 	   List<Long> numberList=new ArrayList<Long>();
// 	   for(Account account:accountList) {
// 		   numberList.add(account.getAccountNumber());
// 	   }
// 	   return numberList;
// 	}
    
    public Long generateAccountNumber() {

        Long value = accountDao.getMaxAccountNumber();

        if (value == null)
            value = 8000001L;
        else
            value = value + 1;

        return value;
    }

    public List<Account> getAccountsByCustomerId() {

        String userId = service.getUserId();
        if (userId == null && org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication() != null) {
            userId = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
        }
        if (userId == null) {
            return accountDao.getAccounts();
        }
        Customer customer = customerDao.getCustomerByUsername(userId);
        if (customer == null) {
            return accountDao.getAccounts();
        }

        return accountDao.getAccountsByCustomerId(customer.getCustomerId());
    }

    public List<Long> getAccountIdsByCustomerId() {

        List<Account> accountList = getAccountsByCustomerId();

        List<Long> numberList = new ArrayList<>();

        for (Account account : accountList) {
            numberList.add(account.getAccountNumber());
        }

        return numberList;
    }

    
}
  

