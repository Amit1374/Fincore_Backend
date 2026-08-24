package edu.infosys.finCoreBankApplication.dao;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import edu.infosys.finCoreBankApplication.bean.CustomerLoan;

public interface CustomerLoanRepository extends JpaRepository<CustomerLoan, String> {

	@Query(value = "SELECT MAX(CAST(SUBSTRING(customer_loan_id, 3) AS UNSIGNED)) FROM customer_loan", nativeQuery = true)
    public Long getMaxCustomerLoanId();

    public List<CustomerLoan> findByStatus(String status);

}
