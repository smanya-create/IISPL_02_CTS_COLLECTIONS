package com.iispl.repository;

import java.util.HashMap;

import com.iispl.model.Account;

public class AccountRepository {
	private static HashMap<String, Account> accountMap = new HashMap<>();
	
	public static void addAccount(Account account) {
		accountMap.put(account.getAccountNumber(), account);
    }

    public static Account getAccount(String accountNumber) {
    	return accountMap.get(accountNumber);
        
    }

    public static void removeAccount(String accountNumber) {
        accountMap.remove(accountNumber);
    }

    public static HashMap<String, Account> getAccountMap() {
		return accountMap;
      
    }
	

}
