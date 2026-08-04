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
				String accountNumber=sc.next();
				Account account=accountService.searchAccount(accountNumber);
				if (account != null) {
					System.out.printf("%-15s %-20s %-15s %-20s%n",
							"Account No", "Customer Name", "Balance", "Branch");
					System.out.println("--------------------------------------------------------------------------");

					System.out.println(account);
					System.out.println("--------------------------------------------------------------------------");
				} else {
					System.out.println("Account Not Found");
				}
				break;

			case 3:
				System.out.println("Enter the account number:");
				accountNumber=sc.next();
				System.out.println("Enter the amount:");
				BigDecimal amount=sc.nextBigDecimal();
				sc.nextLine();
				accountService.updateBalance(accountNumber, amount);
				break;
			case 4:
				System.out.println("Enter the account number");
				accountNumber=sc.next();
				account=accountService.searchAccount(accountNumber);
				if (account == null) {
			        System.out.println("Account Not Found");
			        break;
			    }
				System.out.println("Enter the cheque number");
				String chequeNumber=sc.next();
				System.out.println("Enter the cheque amount");
				BigDecimal chequeAmount=sc.nextBigDecimal();
				sc.nextLine();

				Cheque cheque=new Cheque(chequeNumber,account,chequeAmount);

				try {
					chequeService.processCheque(cheque);
				} catch (AccountNotFoundException | DuplicateChequeException e) {
					// TODO Auto-generated catch block
					System.out.println(e.getMessage());
				}
				break;
			case 5:
				chequeService.displayPriorityCheques();
				break;
			case 6:
				branchService.displayBranchReport();
				break;
			case 7:System.out.println("EXITTED THANKYOU....");
			break;
			default:System.out.println("Invalid Choice");

			}
		}while(choice!=7);

	}

}
