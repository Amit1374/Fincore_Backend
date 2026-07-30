package edu.infosys.finCoreBankApplication.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import edu.infosys.finCoreBankApplication.bean.Customer;
@Repository
public interface CustomerRepository extends JpaRepository <Customer, Long> {

	@Query("SELECT MAX(c.customerId) FROM Customer c")
    Long getMaxCustomerId();

    @Query("SELECT c FROM Customer c WHERE c.status = ?1")
    List<Customer> getCustomerByStatus(String status);
    
    @Query("Select a from Customer a where a.username=?1")
	public Customer getCustomerByUsername(String username);
    
    @Query("Select customerId from Customer where status='A'")
	public List<Long> getAllCustomerIds();
    
 
}
