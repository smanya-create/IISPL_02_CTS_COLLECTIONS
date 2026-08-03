package com.iispl.service;

import com.iispl.exception.AccountNotFoundException;
import com.iispl.exception.DuplicateChequeException;
import com.iispl.model.Cheque;

public interface ChequeService {
	void processCheque(Cheque cheque) throws AccountNotFoundException,
    DuplicateChequeException;;

    void displayPriorityCheques();

    void removeProcessedCheque(Cheque cheque);

}
