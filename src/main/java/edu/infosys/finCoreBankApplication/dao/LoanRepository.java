package edu.infosys.finCoreBankApplication.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import edu.infosys.finCoreBankApplication.bean.Loan;

public interface LoanRepository extends JpaRepository<Loan, String> {

    @Query(value = "SELECT MAX(CAST(SUBSTRING(loan_id, 2) AS UNSIGNED)) FROM loan", nativeQuery = true)
    public Long getMaxLoanId();

}
