package com.iispl.repository;

import java.util.HashMap;
import java.util.Map;

public class BranchRepository {
	private static HashMap<String,Integer> branchReport=new HashMap<>();
	   public static void updateBranchCount(String branchName) {

	       
	    }

	    public static HashMap<String, Integer> getBranchReport() {
			return branchReport;
	     
	    }

}
