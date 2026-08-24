package edu.infosys.finCoreBankApplication.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import edu.infosys.finCoreBankApplication.bean.CustomerLoan;

@Repository
public class CustomerLoanDaoImpl implements CustomerLoanDao {

    @Autowired
    private CustomerLoanRepository customerLoanRepository;

    @Override
    public void addCustomerLoan(CustomerLoan customerLoan) {
        customerLoanRepository.save(customerLoan);
    }

    @Override
    public CustomerLoan getLoanById(String customerLoanId) {
        return customerLoanRepository.findById(customerLoanId).orElse(null);
    }

    @Override
    public List<CustomerLoan> getAllCustomerLoans() {
        return customerLoanRepository.findAll();
    }

    @Override
    public void deleteCustomerLoanById(String customerLoanId) {
        customerLoanRepository.deleteById(customerLoanId);
    }

    @Override
    public Long getMaxCustomerLoanId() {
        return customerLoanRepository.getMaxCustomerLoanId();
    }

    @Override
    public List<CustomerLoan> getCustomerLoanByStatus(String status) {
        return customerLoanRepository.findByStatus(status);
    }
}
