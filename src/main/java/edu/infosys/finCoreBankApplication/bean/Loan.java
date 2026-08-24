package edu.infosys.finCoreBankApplication.bean;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Loan {

    @Id
    private String loanId;

    private String loanName;

    private Double loanAmount;

    private Integer totalTenure;

    private Double interestRate;

    private Double emiPayable;

    private Double totalInterestPayable;

    public Loan() {
        super();
    }

    public Loan(String loanId,
                String loanName,
                Double loanAmount,
                Integer totalTenure,
                Double interestRate,
                Double emiPayable,
                Double totalInterestPayable) {

        super();
        this.loanId = loanId;
        this.loanName = loanName;
        this.loanAmount = loanAmount;
        this.totalTenure = totalTenure;
        this.interestRate = interestRate;
        this.emiPayable = emiPayable;
        this.totalInterestPayable = totalInterestPayable;
    }

    public String getLoanId() {
        return loanId;
    }

    public void setLoanId(String loanId) {
        this.loanId = loanId;
    }

    public String getLoanName() {
        return loanName;
    }

    public void setLoanName(String loanName) {
        this.loanName = loanName;
    }

    public Double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(Double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public Integer getTotalTenure() {
        return totalTenure;
    }

    public void setTotalTenure(Integer totalTenure) {
        this.totalTenure = totalTenure;
    }

    public Double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Double interestRate) {
        this.interestRate = interestRate;
    }

    public Double getEmiPayable() {
        return emiPayable;
    }

    public void setEmiPayable(Double emiPayable) {
        this.emiPayable = emiPayable;
    }

    public Double getTotalInterestPayable() {
        return totalInterestPayable;
    }

    public void setTotalInterestPayable(Double totalInterestPayable) {
        this.totalInterestPayable = totalInterestPayable;
    }
}