package com.company;

import com.company.accounts.Account;
import com.company.hr.Employee;



public class CompanyTest {
 
	public static void main(String[] args) {
		Account ac = new Account(3);
		Employee em = new Employee("Sexyy");
		ac.displayAccountDetails();
		em.displayEmployeeDetails();
		
	}
}
