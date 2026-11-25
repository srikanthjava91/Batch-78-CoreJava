package com.oops.inheritance2;

import java.util.Scanner;

//Sub class or Child class or Derived class 
public class PersonalLoan extends LoanImpl {

	static Scanner sc = new Scanner(System.in);

	@Override
	public void hello() {
		System.out.println("Hello Guys Good Morning ");
		System.out.println("Hello method from Personal Loan  ");
	}

	void personalLoanDocInfo() {
		System.out.println("All documents have Verified !!");
	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		System.out.println("Welcome to Vcube Banking Loan ");

		/// In Java, There are 4 scenarios to create Parent & Child Objects.
///		Scenario1 : 
///		By using Child Object, Child Reference
///		we can call Both Parent & Child class functionalities is the concept of Inheritance. 
		PersonalLoan pl = new PersonalLoan();

		double salary = pl.getCustomerSalary();
		int age = pl.getAge();
		int cibil = pl.getCibilScore();

		if (salary >= 100000.00 && age >= 23 && cibil >= 300 && cibil <= 900 && pl.isAadharValid() && pl.isPanValid()
				&& pl.isPhoneValid()) {
			System.out.println("Congrtualtions !! You are ELigible for Personal Loan");
			System.out.println("Your Rate Of Interest is : " + pl.getROI());
			pl.personalLoanDocInfo();
		} else {
			System.out.println("Focus on your Career !!");
			System.out.println("Sorry for the inconvenience !! Youe Loan got rejected !! ");
		}

		///		Scenario2 :
///		By using Parent Object & Parent Reference 
///		we can access only Parent class functionalities but we cannot child class functionalities.
		LoanImpl l1 = new LoanImpl();
//		CE : The method personalLoanDocInfo() is undefined for the type LoanImpl
//		l1.personalLoanDocInfo();

		///		Q)Can we store Child Object into Parent Reference ..? YES 
///		Q) Can we store Parent Object into Child Reference ..?  NO --> CE		
///		Scenario3 : 
///		By using child Object & Parent Reference means Up-casting
///		We can access only the Parent class functionalities but we cannot child class functionalities directly.
///		
///		By using Up-casting, We can achieve Dynamic Method Dispatching 
///		Dynamic Method Dispatching means, Whenever we create Child Object Parent Reference
///		we can access only Parent class functionalities but 
///		the parent class method overridden in child then instead parent class functionalities 
///  	executes child class functionalities.
		LoanImpl l2 = new PersonalLoan();
		l2.hello();

		///		What is the Advantage of this means, 
///		We can achieve Abstraction through Up-casting like below.
		Loan l3 = new PersonalLoan();
		l3.hello();
		///		CE : The method personalLoanDocInfo() is undefined for the type LoanImpl
///		l2.personalLoanDocInfo();

		///		Scenario4 :
///		By using Parent Object & Child Reference we will get 
///		CE : Type mismatch: cannot convert from LoanImpl to PersonalLoan
///		We cannot store Parent Object into child Reference.
///		So, Down-casting is not possible in java Directly.
///		By using, Type-casting it is possible just for namesake. 
///		But we will get Run-time Exception saying that - ClassCastException
///
//		PersonalLoan pl2 = new LoanImpl();CE : 
		PersonalLoan pl2 = (PersonalLoan) new LoanImpl();
		pl2.hello();

		System.out.println("main method ended ");

	}
}
