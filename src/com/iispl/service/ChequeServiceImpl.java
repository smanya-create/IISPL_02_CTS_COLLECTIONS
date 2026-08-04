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
	public void processCheque(Cheque cheque) throws AccountNotFoundException, DuplicateChequeException {
		// TODO Auto-generated method stub
	
		Account account = AccountRepository.getAccount(
				cheque.getAccount().getAccountNumber());
		if(account == null) {
			throw new AccountNotFoundException("Account Not Found");
		}
		
		if(ChequeRepository.isDuplicate(cheque.getChequeNumber())) {
			throw new DuplicateChequeException("Duplicate Account Found");
		}

	}

	@Override
	public void displayPriorityCheques() {
		// TODO Auto-generated method stub
		for(Cheque cheque : ChequeRepository.getPriorityCheques()) {
			System.out.println(cheque);
		}
		
	}

	@Override
	public void removeProcessedCheque(Cheque cheque) {
		// TODO Auto-generated method stub
		ChequeRepository.removeCheque(cheque);
		System.out.println("Cheque Remove Successfully");
		
	}

	
}
