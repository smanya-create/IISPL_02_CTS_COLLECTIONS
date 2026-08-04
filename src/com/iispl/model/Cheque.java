package com.iispl.model;

import java.math.BigDecimal;

public class Cheque {
	private String chequeNumber;
	private Account account;
	private BigDecimal chequeAmount;
	public Cheque(String chequeNumber, Account account, BigDecimal chequeAmount) {
		this.chequeNumber = chequeNumber;
		this.account = account;
		this.chequeAmount = chequeAmount;
	}
	public String getChequeNumber() {
		return chequeNumber;
	}
	public void setChequeNumber(String chequeNumber) {
		this.chequeNumber = chequeNumber;
	}
	public Account getAccount() {
		return account;
	}
	public void setAccount(Account account) {
		this.account = account;
	}
	public BigDecimal getChequeAmount() {
		return chequeAmount;
	}
	public void setChequeAmount(BigDecimal chequeAmount) {
		this.chequeAmount = chequeAmount;
	}
	@Override
	public String toString() {
		 return String.format(
		            "%-15s %-15s %-15s",
		            chequeNumber,
		            account.getAccountNumber(),
		            chequeAmount);
	}
	
	

}
