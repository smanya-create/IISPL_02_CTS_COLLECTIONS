package com.iispl.service;

import java.util.Map;
import java.util.Map.Entry;

import com.iispl.repository.BranchRepository;

public class BranchServiceImpl implements BranchService {

	@Override
	public void updateBranchCount(String branchName) {
		
		BranchRepository.updateBranchCount(branchName);
		
	}

	@Override
	public void displayBranchReport() {
		
		Map<String, Integer> branchReport=BranchRepository.getBranchReport();
		System.out.printf("%-20s %s%n", "Branch", "Count");
	    System.out.println("--------------------------------");

	    for (Map.Entry<String, Integer> entry : branchReport.entrySet()) {
	        System.out.printf("%-20s %d%n", entry.getKey(), entry.getValue());
	     
	       
		
	}

	} 

}
