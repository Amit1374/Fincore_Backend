package edu.infosys.finCoreBankApplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.infosys.finCoreBankApplication.bean.Customer;
import edu.infosys.finCoreBankApplication.dao.CustomerDao;
import edu.infosys.finCoreBankApplication.service.CustomerService;


@RestController
@RequestMapping("/fincore/")
@CrossOrigin(origins = "http://localhost:3737", allowCredentials = "true")
public class CustomerController {

	@Autowired
	private CustomerDao customerDao;
	
	@Autowired
	private CustomerService service;
	
	
    @PostMapping("/customer")
    public void addCustomer(@RequestBody Customer customer) {

        customer.setCustomerId(service.generateCustomerId());
        customer = service.setCustomerDetails(customer);

        service.addCustomer(customer);
    }

    @PutMapping("/customer")
    public void updateCustomer(@RequestBody Customer customer) {
        service.addCustomer(customer);
    }

    @GetMapping("/customer/{customerId}")
    public Customer getCustomerById(@PathVariable Long customerId) {
        return service.getCustomerById(customerId);
    }

    @GetMapping("/customers")
    public List<Customer> getCustomers() {
        return service.getCustomers();
    }

    @DeleteMapping("/customer/{customerId}")
    public void deleteCustomerById(@PathVariable Long customerId) {
        service.deleteCustomerById(customerId);
    }

    @GetMapping("/customers/status/{status}")
    public List<Customer> getCustomerByStatus(@PathVariable String status) {
        return service.getCustomerByStatus(status);
    }

    @GetMapping("/cust-id")
    public Long generateCustomerId() {
        return service.generateCustomerId();
    }

    @GetMapping("/cust-chk")
    public Integer checkCustomer() {

        int flag = -1;

        if (service.checkCustomer())
            flag = 1;
        else
            flag = 0;

        return flag;
    }

    @GetMapping("/cust-user")
    public Customer getCustomerByUsername() {
        return service.getCustomerByUsername();
    }

    @GetMapping("/cust-ids")
    public List<Long> getAllCustomerIds() {
        return service.getAllCustomerIds();
    }
	
 
}
