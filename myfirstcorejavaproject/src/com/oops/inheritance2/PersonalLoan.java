package com.oops.inheritance2;

import java.util.Scanner;

public class PersonalLoan extends LoanImpl {

	static Scanner sc = new Scanner(System.in);

	void personalLoanDocInfo() {
		System.out.println("All documents have Verified !!");
	}

	public static void main(String[] args) {
		System.out.println("main metho started ");
		System.out.println("Welcome to Vcube Banking Loan ");

		// By using Child Object, Child Reference
//		we can call the Both Parent & Child class functionalities is the concept of Inheritance 
		PersonalLoan pl = new PersonalLoan();

		double salary = pl.getCustomerSalary();
		int age = pl.getAge();
		int cibil = pl.getCibilScore();

		if (salary >= 100000.00 && age >= 23 && cibil >= 300 && cibil <= 900 ) {
			System.out.println("Congrtualtions !! You are ELigible for Personal Loan");
			System.out.println("Your Rate Of Interest is : " + pl.getROI());
		} else {
			System.out.println("Focus on your Career !!");
			System.out.println("Sorry for the inconvenience !! Youe Loann got rejected !! ");
		}

		System.out.println("main metho ended ");

	}
}
