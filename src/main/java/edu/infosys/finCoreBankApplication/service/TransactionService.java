package edu.infosys.finCoreBankApplication.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.infosys.finCoreBankApplication.bean.Account;
import edu.infosys.finCoreBankApplication.bean.Transaction;
import edu.infosys.finCoreBankApplication.bean.TransferRequest;
import edu.infosys.finCoreBankApplication.dao.AccountDao;
import edu.infosys.finCoreBankApplication.dao.TransactionDao;

@Service
public class TransactionService {
	
	@Autowired
	private TransactionDao transactionDao;
	@Autowired
	private AccountDao accountDao;
	
//	public String generateTransactionNumber() {
//		Long value=transactionDao.getMaxTransactionId();
//		
//		 if(value==null)
//			 value=1000001L;
//		 else
//			 value=value+1;
//		 String newId="T"+value;
//		 return newId;
//	}
//	
//	public void balanceUpdate(Transaction transaction) {
//		Account account=accountDao.getAccountByNumber(transaction.getAccountNumber());
//		double balance=account.getBalance();
//		if(transaction.getTransactionType().equalsIgnoreCase("Deposit")) {
//			balance=balance+transaction.getTransactionAmount();
//		}
//		else if(transaction.getTransactionType().equalsIgnoreCase("Withdraw")) {
//			balance=balance-transaction.getTransactionAmount();
//		}
//		account.setBalance(balance);
//		accountDao.addAccount(account);
//	}
 
	public String generateTransactionNumber() {

        Long value = transactionDao.getMaxTransactionId();

        if (value == null)
            value = 1000001L;
        else
            value = value + 1;

        return "T" + value;
    }

    public void addTransaction(Transaction transaction) {
        transactionDao.addTransaction(transaction);
    }

    public Transaction getTransactionById(String transactionId) {
        return transactionDao.getTransactionById(transactionId);
    }

    public List<Transaction> getAllTransactions() {
        return transactionDao.getAllTransactions();
    }

    public void deleteTranscationById(String transactionId) {
        transactionDao.deleteTranscationById(transactionId);
    }

    public List<Transaction> getTransactionByCustomer(Long customerId) {
        return transactionDao.getTransactionByCustomer(customerId);
    }

    public List<Transaction> getTransactionByAccount(Long accountNumber) {
        return transactionDao.getTransactionByAccount(accountNumber);
    }

    public List<Transaction> getTransactionByType(String type) {
        return transactionDao.getTransactionByType(type);
    }

    public Double getBalanceByAccountNumber(Long accountNumber) {
        return accountDao.getBalanceByAccountNumber(accountNumber);
    }

    public void balanceUpdate(Transaction transaction) {

        Account account =
                accountDao.getAccountByNumber(transaction.getAccountNumber());

        Double balance = account.getBalance();

        if (transaction.getTransactionType().equalsIgnoreCase("Deposit")) {

            balance = balance + transaction.getTransactionAmount();

        } else if (transaction.getTransactionType().equalsIgnoreCase("Withdraw")) {

            balance = balance - transaction.getTransactionAmount();
        }

        account.setBalance(balance);

        accountDao.addAccount(account);
    }

    @Transactional(rollbackFor = Exception.class)
    public Integer transferMoney(TransferRequest request) {
        if (request.getSenderAccountNumber() == null || request.getReceiverAccountNumber() == null ||
            request.getSenderAccountNumber().equals(request.getReceiverAccountNumber())) {
            return 4; // Cannot transfer to same account or invalid inputs
        }

        Account senderAccount = accountDao.getAccountByNumber(request.getSenderAccountNumber());
        if (senderAccount == null) {
            return 2; // Sender account not found or invalid
        }

        Account receiverAccount = accountDao.getAccountByNumber(request.getReceiverAccountNumber());
        if (receiverAccount == null) {
            return 3; // Receiver account not found
        }

        Double senderBalance = senderAccount.getBalance();
        if (senderBalance == null || senderBalance - request.getAmount() < 0) {
            return 2; // Insufficient balance
        }

        // Debit Sender
        senderAccount.setBalance(senderBalance - request.getAmount());
        accountDao.addAccount(senderAccount);

        // Credit Receiver
        Double receiverBalance = receiverAccount.getBalance() == null ? 0.0 : receiverAccount.getBalance();
        receiverAccount.setBalance(receiverBalance + request.getAmount());
        accountDao.addAccount(receiverAccount);

        // Generate IDs safely for both transactions
        Long maxId = transactionDao.getMaxTransactionId();
        if (maxId == null) {
            maxId = 1000001L;
        } else {
            maxId = maxId + 1;
        }
        String debitId = "T" + maxId;
        String creditId = "T" + (maxId + 1);

        Transaction debitTrans = new Transaction(debitId, senderAccount.getAccountNumber(),
                senderAccount.getCustomerId(), request.getAmount(), "Transfer-Debit",
                LocalDate.now().toString());
        transactionDao.addTransaction(debitTrans);

        Transaction creditTrans = new Transaction(creditId, receiverAccount.getAccountNumber(),
                receiverAccount.getCustomerId(), request.getAmount(), "Transfer-Credit",
                LocalDate.now().toString());
        transactionDao.addTransaction(creditTrans);

        return 1; // Success
    }

}
