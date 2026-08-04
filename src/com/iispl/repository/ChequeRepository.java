package com.iispl.repository;

import java.util.HashSet;
import java.util.TreeSet;

import com.iispl.comparator.ChequePriorityComparator;
import com.iispl.model.Cheque;

public class ChequeRepository {
	private static HashSet<String> processedChequeNumbers = new HashSet<>();

	private static TreeSet<Cheque> priorityCheques =
	        new TreeSet<>(new ChequePriorityComparator());
	
	public static boolean isDuplicate(String chequeNumber) {
        return processedChequeNumbers.contains(chequeNumber);
    }

    public static void addProcessedChequeNumber(String chequeNumber) {
    	processedChequeNumbers.add(chequeNumber);
    }

    public static void addCheque(Cheque cheque) {
    	priorityCheques.add(cheque);
    }

    public static void removeCheque(Cheque cheque) {
    	priorityCheques.remove(cheque);
       
    }

    public static TreeSet<Cheque> getPriorityCheques() {
        return priorityCheques;
    }

    public static HashSet<String> getProcessedChequeNumbers() {
        return processedChequeNumbers;
    }

}
