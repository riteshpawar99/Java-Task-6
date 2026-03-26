package com.company.accounts;

public class Account {
	int empId;

	public Account(int empId) {
		super();
		this.empId = empId;
	}
	public void displayAccountDetails() {
		System.out.println("empID: "+empId);
		
	}
}