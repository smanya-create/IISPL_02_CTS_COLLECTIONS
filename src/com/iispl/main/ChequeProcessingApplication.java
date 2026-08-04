package com.iispl.main;

import java.math.BigDecimal;
import java.util.Scanner;

import com.iispl.exception.AccountNotFoundException;
import com.iispl.exception.DuplicateChequeException;
import com.iispl.model.Account;
import com.iispl.model.Cheque;
import com.iispl.service.AccountService;
import com.iispl.service.AccountServiceImpl;
import com.iispl.service.BranchService;
import com.iispl.service.BranchServiceImpl;
import com.iispl.service.ChequeService;
import com.iispl.service.ChequeServiceImpl;
import com.iispl.utility.SampleData;

public class ChequeProcessingApplication {
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        AccountService accountService = new AccountServiceImpl();
	        ChequeService chequeService = new ChequeServiceImpl();
	        BranchService branchService = new BranchServiceImpl();
	        
	        SampleData.loadSampleAccounts();
	        int choice;
	        do {
	            System.out.println("\n========== CTS MENU ==========");
	            System.out.println("1. Display All Accounts");
	            System.out.println("2. Search Account");
	            System.out.println("3. Update Balance");
	            System.out.println("4. Process Cheque");
	            System.out.println("5. Display Priority Cheques");
	            System.out.println("6. Display Branch Report");
	            System.out.println("7. Exit");
	            System.out.print("Enter choice : ");
	            choice=sc.nextInt();
	            switch(choice) {
	            case 1:
	            	accountService.displayAllAccounts();
	            break;
	            case 2:
	            	System.out.println("Enter the account number:");
	            	String accountNumber=sc.nextLine();
	            	accountService.searchAccount(accountNumber);
	            break;
	            case 3:
	            	System.out.println("Enter the account number:");
	            	accountNumber=sc.nextLine();
	            	System.out.println("Enter the amount:");
	            	BigDecimal amount=sc.nextBigDecimal();
	            	accountService.updateBalance(accountNumber, amount);
	            break;
	            case 4:
	            	System.out.println("Enter the account number");
	            	accountNumber=sc.nextLine();
	            	Account account=accountService.searchAccount(accountNumber);
	            	System.out.println("Enter the cheque number");
	            	String chequeNumber=sc.nextLine();
	            	System.out.println("Enter the cheque amount");
	            	BigDecimal chequeAmount=sc.nextBigDecimal();
	            	
	            	Cheque cheque=new Cheque(chequeNumber,account,chequeAmount);
	            	
	            	
	            	
	            	
	            
	           
	            }
	        }while(choice!=7);
	         
	}

}
