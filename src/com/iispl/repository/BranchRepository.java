package com.iispl.repository;

import java.util.HashMap;
import java.util.Map;

public class BranchRepository {
	private static HashMap<String,Integer> branchReport=new HashMap<>();
	
//Updating Branch Count
	   public static void updateBranchCount(String branchName) {
		   
		   if(branchReport.containsKey(branchName)) {
			   int count = branchReport.get(branchName);
			   branchReport.put(branchName, count+1);
		   }else {
			   branchReport.put(branchName, 1);
		   }

	       
	    }

//Display the Branch Report
	    public static HashMap<String, Integer> getBranchReport() {
			return branchReport;
	     
	    }
	    

}
