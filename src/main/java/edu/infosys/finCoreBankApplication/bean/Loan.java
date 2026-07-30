package edu.infosys.finCoreBankApplication.bean;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Loan {

    @Id
    private Long loanId;

    private Long customerId;
    private Double loanAmount;
    private String loanType;
    private Integer tenureMonths;
    private Double interestRate;
    private String loanDate;
    private String status; // "PENDING", "APPROVED", "REJECTED"
    private Long linkedAccountNumber;
    private String remarks;

    public Loan() {
    }

    public Loan(Long loanId, Long customerId, Double loanAmount, String loanType,
                Integer tenureMonths, Double interestRate, String loanDate,
                String status, Long linkedAccountNumber, String remarks) {
        this.loanId = loanId;
        this.customerId = customerId;
        this.loanAmount = loanAmount;
        this.loanType = loanType;
        this.tenureMonths = tenureMonths;
        this.interestRate = interestRate;
        this.loanDate = loanDate;
        this.status = status;
        this.linkedAccountNumber = linkedAccountNumber;
        this.remarks = remarks;
    }

    public Long getLoanId() {
        return loanId;
    }

    public void setLoanId(Long loanId) {
        this.loanId = loanId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(Double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public String getLoanType() {
        return loanType;
    }

    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }

    public Integer getTenureMonths() {
        return tenureMonths;
    }

    public void setTenureMonths(Integer tenureMonths) {
        this.tenureMonths = tenureMonths;
    }

    public Double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Double interestRate) {
        this.interestRate = interestRate;
    }

    public String getLoanDate() {
        return loanDate;
    }

    public void setLoanDate(String loanDate) {
        this.loanDate = loanDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getLinkedAccountNumber() {
        return linkedAccountNumber;
    }

    public void setLinkedAccountNumber(Long linkedAccountNumber) {
        this.linkedAccountNumber = linkedAccountNumber;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
