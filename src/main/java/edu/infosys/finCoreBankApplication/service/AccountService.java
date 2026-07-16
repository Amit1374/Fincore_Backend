package edu.infosys.finCoreBankApplication.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.infosys.finCoreBankApplication.bean.Account;
import edu.infosys.finCoreBankApplication.dao.AccountDao;

@Service
public class AccountService {

    @Autowired
    private AccountDao accountDao;

    public Long generateAccountNumber() {

        Long value = accountDao.GetMaxAccountNumber();

        if (value == null)
            value = 2000001L;
        else
            value = value + 1;

        return value;
    }

    public Account setAccountDetails(Account account) {

        account.setAccountNumber(generateAccountNumber());
        account.setBalance(0.0);
        account.setStatus("ACTIVE");

        return account;
    }

}