package com.iispl.utility;

import java.math.BigDecimal;

import com.iispl.model.Account;
import com.iispl.model.Cheque;
import com.iispl.repository.AccountRepository;
import com.iispl.repository.ChequeRepository;

public class SampleData {
	public static void loadSampleAccounts() {

        AccountRepository.addAccount(new Account("SB1001", "Rahul",
                new BigDecimal("50000"), "Bangalore"));

        AccountRepository.addAccount(new Account("SB1002", "Priya",
                new BigDecimal("75000"), "Thrissur"));

        AccountRepository.addAccount(new Account("SB1003", "Anil",
                new BigDecimal("90000"), "Bangalore"));

        AccountRepository.addAccount(new Account("SB1004", "Sneha",
                new BigDecimal("65000"), "Kochi"));

        AccountRepository.addAccount(new Account("SB1005", "Arjun",
                new BigDecimal("120000"), "Thrissur"));
    }

    public static void loadSampleCheques() {

        Account a1 = AccountRepository.getAccount("SB1001");
        Account a2 = AccountRepository.getAccount("SB1002");
        Account a3 = AccountRepository.getAccount("SB1003");
        Account a4 = AccountRepository.getAccount("SB1004");
        Account a5 = AccountRepository.getAccount("SB1005");

        ChequeRepository.addCheque(new Cheque("CH1001", a1,
                new BigDecimal("25000")));

        ChequeRepository.addCheque(new Cheque("CH1002", a2,
                new BigDecimal("75000")));

        ChequeRepository.addCheque(new Cheque("CH1003", a3,
                new BigDecimal("10000")));

        ChequeRepository.addCheque(new Cheque("CH1004", a4,
                new BigDecimal("50000")));

        ChequeRepository.addCheque(new Cheque("CH1005", a5,
                new BigDecimal("30000")));

}
}
