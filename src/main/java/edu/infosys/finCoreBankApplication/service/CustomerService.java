package edu.infosys.finCoreBankApplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.infosys.finCoreBankApplication.bean.BankUser;
import edu.infosys.finCoreBankApplication.bean.Customer;
import edu.infosys.finCoreBankApplication.dao.CustomerDao;

@Service
public class CustomerService {
	@Autowired
	private CustomerDao customerDao;
	
	@Autowired
	private BankUserService service;
	
//	  public Long generateCustomerId() {
//		  
//	        Long value = customerDao.getMaxCustomerId();
//	 
//	        if (value == null)
//	            value = 1000001L;
//	        else
//	            value = value + 1;
//	 
//	        return value;
//	    }
//	 
//	    public Customer setCustomerDetails(Customer customer) {
//	 
//	        BankUser user = service.getUser();
//	 
//	        customer.setCustomerName(user.getPersonalName());
//	        customer.setUsername(user.getUsername());
//	        customer.setEmail(user.getEmail());
//	 
//	        return customer;
//	    }
//	 
//	    public Boolean checkCustomer() {
//	 
//	        String username = service.getUser().getUsername();
//	 
//	        Customer customer = customerDao.getCustomerByUsername(username);
//	 
//	        if (customer == null || customer.getStatus().equalsIgnoreCase("R"))
//	            return true;
//	        else
//	            return false;
//	    }
//	 
//	    public Customer getCustomerByUsername() {
//	 
//	        String username = service.getUser().getUsername();
//	 
//	        return customerDao.getCustomerByUsername(username);
//	    }
//	 
//	    public List<Long> getAllCustomerIds() {
//	        return customerDao.getAllCustomerIds();
//	    }
//	 
//	    public void addCustomer(Customer customer) {
//	        customerDao.addCustomer(customer);
//	    }
//	 
//	    public Customer getCustomerById(Long customerId) {
//	        return customerDao.getCustomerById(customerId);
//	    }
//	 
//	    public List<Customer> getCustomers() {
//	        return customerDao.getCustomers();
//	    }
//	 
//	    public void deleteCustomerById(Long customerId) {
//	        customerDao.deleteCustomerById(customerId);
//	    }
//	 
//	    public List<Customer> getCustomerByStatus(String status) {
//	        return customerDao.getCustomerByStatus(status);
//	    }
	
	
    public Long generateCustomerId() {

        Long value = customerDao.getMaxCustomerId();

        if (value == null)
            value = 1000001L;
        else
            value = value + 1;

        return value;
    }

    public Customer setCustomerDetails(Customer customer) {

        BankUser user = service.getUser();

        customer.setCustomerName(user.getPersonalName());
        customer.setUsername(user.getUsername());
        customer.setEmail(user.getEmail());

        return customer;
    }

    public Boolean checkCustomer() {

        String username = service.getUser().getUsername();

        Customer customer = customerDao.getCustomerByUsername(username);

        if (customer == null || customer.getStatus().equalsIgnoreCase("R"))
            return true;
        else
            return false;
    }

    public Customer getCustomerByUsername() {

        String username =service.getUser().getUsername();

        return customerDao.getCustomerByUsername(username);
    }

    public List<Long> getAllCustomerIds() {
        return customerDao.getAllCustomerIds();
    }

    public void addCustomer(Customer customer) {
        customerDao.addCustomer(customer);
    }

    public Customer getCustomerById(Long customerId) {
        return customerDao.getCustomerById(customerId);
    }

    public List<Customer> getCustomers() {
        return customerDao.getCustomers();
    }

    public void deleteCustomerById(Long customerId) {
        customerDao.deleteCustomerById(customerId);
    }

    public List<Customer> getCustomerByStatus(String status) {
        return customerDao.getCustomerByStatus(status);
    }

	
 

}
