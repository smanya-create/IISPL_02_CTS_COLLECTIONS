package com.iispl.service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import com.iispl.exception.AccountNotFoundException;
import com.iispl.model.Account;
import com.iispl.repository.AccountRepository;

public class AccountServiceImpl implements AccountService {
	HashMap<String,Account> accountMap=AccountRepository.getAccountMap();
	@Override
	
	public Account searchAccount(String accountNumber) {
		System.out.println("Searching for: " + accountNumber);
	    return AccountRepository.getAccount(accountNumber);
	}

	@Override
	public void updateBalance(String accountNumber, BigDecimal amount) {
		// TODO Auto-generated method stub
		try {
		if(accountMap.containsKey(accountNumber)) {
			Account account=accountMap.get(accountNumber);
			accountMap.put(accountNumber,new Account(account.getAccountNumber(),account.getCustomerName(),account.getAccountBalance().add(amount),account.getBranchName()));
			System.out.println("Amount Upadted Successfully ");
			System.out.println("New Balance = "+account.getAccountBalance().add(amount));
			
		}
		else {
			throw new AccountNotFoundException("Account Not Found");
		}
		}
		catch(AccountNotFoundException e) {
			System.out.println(e.getMessage());;
		}
		
	}

	@Override
	public void deleteAccount(String accountNumber) {
		// TODO Auto-generated method stub
		try {
			if(accountMap.containsKey(accountNumber)) {
				accountMap.remove(accountNumber);
			}
			else {
				throw new AccountNotFoundException("Account Not Found");
			}
	}
		catch(AccountNotFoundException e) {
			System.out.println(e.getMessage());
		}
	}
	@Override
	public void displayAllAccounts() {
		// TODO Auto-generated method stub
		System.out.printf("%-15s %-20s %-15s %-20s%n","Account No", "Customer Name", "Balance", "Branch");
		System.out.println("--------------------------------------------------------------------------");
		for(Map.Entry<String, Account> entry:accountMap.entrySet()) {
			Account account=entry.getValue();
			System.out.printf("%-15s %-20s %-15s %-20s%n",account.getAccountNumber(),account.getCustomerName(),account.getAccountBalance(),account.getBranchName());
			
		}
		System.out.println("--------------------------------------------------------------------------");
		
	}



}
