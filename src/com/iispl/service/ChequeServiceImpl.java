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
		
	}

	@Override
	public void displayPriorityCheques() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void removeProcessedCheque(Cheque cheque) {
		// TODO Auto-generated method stub
		
	}

	
}
