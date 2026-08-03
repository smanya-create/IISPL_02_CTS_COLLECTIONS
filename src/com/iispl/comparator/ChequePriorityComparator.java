package com.iispl.comparator;

import java.util.Comparator;

import com.iispl.model.Cheque;

public class ChequePriorityComparator implements Comparator<Cheque>{

	@Override
	public int compare(Cheque o1, Cheque o2) {
		// TODO Auto-generated method stub
		 int amountCompare = o2.getChequeAmount().compareTo(o1.getChequeAmount());

		    if (amountCompare != 0) {
		        return amountCompare;
		    }

		    return o1.getChequeNumber().compareTo(o2.getChequeNumber());
	}

}
