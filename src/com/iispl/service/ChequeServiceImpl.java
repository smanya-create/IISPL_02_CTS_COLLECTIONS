package com.iispl.service;

import com.iispl.exception.AccountNotFoundException;
import com.iispl.exception.DuplicateChequeException;
import com.iispl.model.Account;
import com.iispl.model.Cheque;
import com.iispl.repository.AccountRepository;
import com.iispl.repository.BranchRepository;
import com.iispl.repository.ChequeRepository;

public class ChequeServiceImpl implements ChequeService {

	@Override
	public void processCheque(Cheque cheque) {

	    try {

	        if (cheque.getAccount() == null) {
	            throw new AccountNotFoundException("Account Not Found");
	        }

	        Account account = AccountRepository.getAccount(
	                cheque.getAccount().getAccountNumber());

	        if (account == null) {
	            throw new AccountNotFoundException("Account Not Found");
	        }

	        if (ChequeRepository.isDuplicate(cheque.getChequeNumber())) {
	            throw new DuplicateChequeException("Duplicate Cheque Number");
	        }

	        ChequeRepository.addCheque(cheque);
	        ChequeRepository.addProcessedChequeNumber(cheque.getChequeNumber());
	        BranchRepository.updateBranchCount(account.getBranchName());

	        System.out.println("Cheque Processed Successfully");

	    } catch (AccountNotFoundException | DuplicateChequeException e) {
	        System.out.println(e.getMessage());
	    }
	}

	@Override
	public void displayPriorityCheques() {
		// TODO Auto-generated method stub
		System.out.printf("%-15s %-15s %-15s%n",
				"Cheque No", "Account No", "Amount");
		System.out.println("-----------------------------------------------");
		for(Cheque cheque : ChequeRepository.getPriorityCheques()) {
			System.out.println(cheque);
		}

		System.out.println("-----------------------------------------------");

	}

	@Override
	public void removeProcessedCheque(Cheque cheque) {
		// TODO Auto-generated method stub
		ChequeRepository.removeCheque(cheque);
		System.out.println("Cheque Remove Successfully");

	}


}
