package com.iispl.model;

import java.math.BigDecimal;

public class Account {
	private String accountNumber;
	private String customerName;
	private BigDecimal accountBalance;
	private String branchName;
	public Account(String accountNumber, String customerName, BigDecimal accountBalance, String branchName) {
		this.accountNumber = accountNumber;
		this.customerName = customerName;
		this.accountBalance = accountBalance;
		this.branchName = branchName;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public BigDecimal getAccountBalance() {
		return accountBalance;
	}
	public void setAccountBalance(BigDecimal accountBalance) {
		this.accountBalance = accountBalance;
	}
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	@Override
	public String toString() {
		return String.format(
	            "%-15s %-20s %-15s %-20s",
	            accountNumber,
	            customerName,
	            accountBalance,
	            branchName);
	}
	
	
	

}
