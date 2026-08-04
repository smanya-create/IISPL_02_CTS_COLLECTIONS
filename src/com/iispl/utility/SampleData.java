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
        AccountRepository.addAccount(new Account("SB1006", "Neha",
                new BigDecimal("85000"), "Kochi"));

        AccountRepository.addAccount(new Account("SB1007", "Kiran",
                new BigDecimal("45000"), "Bangalore"));

        AccountRepository.addAccount(new Account("SB1008", "Divya",
                new BigDecimal("98000"), "Thrissur"));

        AccountRepository.addAccount(new Account("SB1009", "Rohit",
                new BigDecimal("150000"), "Chennai"));

        AccountRepository.addAccount(new Account("SB1010", "Ananya",
                new BigDecimal("67000"), "Hyderabad"));

        AccountRepository.addAccount(new Account("SB1011", "Vishal",
                new BigDecimal("72000"), "Mysore"));

        AccountRepository.addAccount(new Account("SB1012", "Meera",
                new BigDecimal("110000"), "Kochi"));

        AccountRepository.addAccount(new Account("SB1013", "Sanjay",
                new BigDecimal("56000"), "Thrissur"));

        AccountRepository.addAccount(new Account("SB1014", "Pooja",
                new BigDecimal("134000"), "Bangalore"));

        AccountRepository.addAccount(new Account("SB1015", "Nikhil",
                new BigDecimal("92000"), "Coimbatore"));
    }

    
}
