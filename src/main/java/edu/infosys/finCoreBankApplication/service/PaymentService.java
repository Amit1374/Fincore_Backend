package edu.infosys.finCoreBankApplication.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.infosys.finCoreBankApplication.bean.Account;
import edu.infosys.finCoreBankApplication.bean.CustomerLoan;
import edu.infosys.finCoreBankApplication.bean.Payment;
import edu.infosys.finCoreBankApplication.dao.AccountDao;
import edu.infosys.finCoreBankApplication.dao.CustomerLoanDao;
import edu.infosys.finCoreBankApplication.dao.PaymentDao;
import jakarta.transaction.Transactional;

@Service
public class PaymentService {

    @Autowired
    private PaymentDao paymentDao;

    @Autowired
    private AccountDao accountDao;

    @Autowired
    private CustomerLoanDao customerLoanDao;


    // =====================================================
    // MAKE PAYMENT
    // =====================================================

    @Transactional
    public Payment makePayment(Payment payment) {

        if (payment == null) {
            throw new RuntimeException(
                    "Payment details are required."
            );
        }


        // =====================================================
        // 1. GET CUSTOMER LOAN
        // =====================================================

        CustomerLoan customerLoan =
                customerLoanDao.getLoanById(
                        payment.getCustomerLoanId()
                );

        if (customerLoan == null) {

            throw new RuntimeException(
                    "Customer loan not found: "
                    + payment.getCustomerLoanId()
            );
        }


        // =====================================================
        // 2. CHECK LOAN STATUS
        // =====================================================

        if (customerLoan.getStatus() == null ||
            (!"APPROVED".equalsIgnoreCase(customerLoan.getStatus()) && 
             !"A".equalsIgnoreCase(customerLoan.getStatus()))) {

            throw new RuntimeException(
                    "Loan is not approved."
            );
        }


        // =====================================================
        // 3. GET CUSTOMER ID
        // =====================================================

        Long customerId =
                customerLoan.getCustomerId();

        if (customerId == null) {

            throw new RuntimeException(
                    "Customer ID not found."
            );
        }


        // =====================================================
        // 4. GET PAYMENT AMOUNT
        // =====================================================

        Double paymentAmount =
                payment.getAmount();

        if (paymentAmount == null ||
            paymentAmount <= 0) {

            throw new RuntimeException(
                    "Invalid payment amount."
            );
        }


        // =====================================================
        // 5. CHECK LOAN TENURE
        // =====================================================

        Integer paidTenure =
                customerLoan.getPaidTenure();

        if (paidTenure == null) {
            paidTenure = 0;
        }


        Integer totalTenure =
                customerLoan.getTotalTenure();

        if (totalTenure == null ||
            totalTenure <= 0) {

            throw new RuntimeException(
                    "Loan tenure is not available."
            );
        }


        if (paidTenure >= totalTenure) {

            throw new RuntimeException(
                    "All EMIs have already been paid."
            );
        }


        // =====================================================
        // 6. GET THE EXACT SAVINGS ACCOUNT USED FOR LOAN
        // =====================================================
        //
        // IMPORTANT:
        //
        // Do NOT search the customer's accounts and select
        // the first Savings/Current account.
        //
        // We use the savingsAccountNumber stored inside
        // CustomerLoan.
        //
        // Example:
        //
        // customerLoan CL0001
        // savingsAccountNumber = 8000004
        //
        // Therefore payment MUST come from 8000004.
        //

        Long savingsAccountNumber =
                customerLoan.getSavingsAccountNumber();

        if (savingsAccountNumber == null) {

            throw new RuntimeException(
                    "Savings account number is not associated "
                    + "with this loan."
            );
        }


        System.out.println(
                "LOAN PAYMENT SOURCE ACCOUNT: "
                + savingsAccountNumber
        );


        // =====================================================
        // 7. GET SAVINGS ACCOUNT
        // =====================================================

        Account paymentAccount =
                accountDao.getAccountByNumber(
                        savingsAccountNumber
                );

        if (paymentAccount == null) {

            throw new RuntimeException(
                    "Payment account not found: "
                    + savingsAccountNumber
            );
        }


        System.out.println(
                "PAYMENT ACCOUNT FOUND: "
                + paymentAccount.getAccountNumber()
        );

        System.out.println(
                "PAYMENT ACCOUNT TYPE: "
                + paymentAccount.getAccountType()
        );

        System.out.println(
                "PAYMENT ACCOUNT BALANCE: "
                + paymentAccount.getBalance()
        );


        // =====================================================
        // 8. VERIFY CUSTOMER
        // =====================================================

        if (!customerId.equals(
                paymentAccount.getCustomerId()
        )) {

            throw new RuntimeException(
                    "Payment account does not belong "
                    + "to the customer."
            );
        }


        // =====================================================
        // 9. VERIFY ACCOUNT TYPE
        // =====================================================

        if (paymentAccount.getAccountType() == null ||
            !"SAVINGS".equalsIgnoreCase(
                    paymentAccount.getAccountType()
            )) {

            throw new RuntimeException(
                    "Loan payment must be made from "
                    + "the Savings account associated "
                    + "with the loan."
            );
        }


        // =====================================================
        // 10. VERIFY ACCOUNT STATUS
        // =====================================================

        if (paymentAccount.getStatus() == null ||
            (!"A".equalsIgnoreCase(paymentAccount.getStatus()) &&
             !"Active".equalsIgnoreCase(paymentAccount.getStatus()))) {

            throw new RuntimeException(
                    "Payment account is not active."
            );
        }


        // =====================================================
        // 11. CHECK SAVINGS ACCOUNT BALANCE
        // =====================================================

        Double currentBalance =
                paymentAccount.getBalance();

        if (currentBalance == null) {
            currentBalance = 0.0;
        }


        if (currentBalance < paymentAmount) {

            throw new RuntimeException(
                    "Insufficient account balance. "
                    + "Available balance: ₹"
                    + currentBalance
            );
        }


        // =====================================================
        // 12. GET LOAN ACCOUNT
        // =====================================================
        //
        // Find the active Loan account belonging to the
        // same customer.
        //

        Account loanAccount = null;

        for (Account account :
                accountDao.getAccountsByCustomerId(customerId)) {

            if (account.getAccountType() == null) {
                continue;
            }

            if (account.getAccountType()
                    .trim()
                    .equalsIgnoreCase("LOAN")) {

                if (account.getStatus() != null &&
                    (account.getStatus().trim().equalsIgnoreCase("A") ||
                     account.getStatus().trim().equalsIgnoreCase("Active"))) {

                    loanAccount = account;
                    break;
                }
            }
        }


        if (loanAccount == null) {

            throw new RuntimeException(
                    "Active Loan account not found "
                    + "for customer: "
                    + customerId
            );
        }


        System.out.println(
                "LOAN ACCOUNT: "
                + loanAccount.getAccountNumber()
        );

        System.out.println(
                "LOAN ACCOUNT OLD BALANCE: "
                + loanAccount.getBalance()
        );


        // =====================================================
        // 13. DEDUCT PAYMENT FROM SAVINGS ACCOUNT
        // =====================================================

        double newSavingsBalance =
                currentBalance - paymentAmount;

        paymentAccount.setBalance(
                newSavingsBalance
        );

        accountDao.addAccount(
                paymentAccount
        );


        System.out.println(
                "SAVINGS ACCOUNT "
                + paymentAccount.getAccountNumber()
                + " NEW BALANCE: "
                + newSavingsBalance
        );


        // =====================================================
        // 14. ADD PAYMENT TO LOAN ACCOUNT
        // =====================================================

        Double loanBalance =
                loanAccount.getBalance();

        if (loanBalance == null) {
            loanBalance = 0.0;
        }


        double newLoanBalance =
                loanBalance + paymentAmount;

        loanAccount.setBalance(
                newLoanBalance
        );

        accountDao.addAccount(
                loanAccount
        );


        System.out.println(
                "LOAN ACCOUNT "
                + loanAccount.getAccountNumber()
                + " NEW BALANCE: "
                + newLoanBalance
        );


        // =====================================================
        // 15. STORE ACTUAL PAYMENT ACCOUNT NUMBER
        // =====================================================
        //
        // Payment table will contain:
        //
        // account_number = 8000004
        //
        // NOT the Loan account number.
        //

        payment.setAccountNumber(
                paymentAccount.getAccountNumber()
        );


        // =====================================================
        // 16. SET TENURE NUMBER
        // =====================================================

        payment.setTenureNumber(
                paidTenure + 1
        );


        // =====================================================
        // 17. SAVE PAYMENT
        // =====================================================

        paymentDao.addPayment(
                payment
        );


        // =====================================================
        // 18. UPDATE CUSTOMER LOAN
        // =====================================================

        Double amountPaid =
                customerLoan.getAmountPaidTillDate();

        if (amountPaid == null) {
            amountPaid = 0.0;
        }


        customerLoan.setPaidTenure(
                paidTenure + 1
        );


        customerLoan.setAmountPaidTillDate(
                amountPaid + paymentAmount
        );


        // =====================================================
        // 19. CHECK LOAN COMPLETION
        // =====================================================

        if (customerLoan.getPaidTenure()
                >= totalTenure) {

            customerLoan.setStatus(
                    "PAID"
            );

            customerLoan.setCompleteDate(
                    LocalDate.now().toString()
            );
        }


        // =====================================================
        // 20. SAVE CUSTOMER LOAN
        // =====================================================

        customerLoanDao.addCustomerLoan(
                customerLoan
        );


        // =====================================================
        // 21. RETURN PAYMENT
        // =====================================================

        return payment;
    }


    // =====================================================
    // GENERATE PAYMENT ID
    // =====================================================

    public Long generatePaymentId() {

        Long value =
                paymentDao.getMaxPaymentId();

        if (value == null) {

            value = 1001L;

        } else {

            value = value + 1;
        }

        return value;
    }
}