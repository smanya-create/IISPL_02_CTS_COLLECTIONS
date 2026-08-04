package com.iispl.service;

import java.math.BigDecimal;

import com.iispl.exception.AccountNotFoundException;
import com.iispl.model.Account;

public interface AccountService {


    Account searchAccount(String accountNumber);

    void updateBalance(String accountNumber, BigDecimal amount);

    void deleteAccount(String accountNumber);

    void displayAllAccounts();

}
