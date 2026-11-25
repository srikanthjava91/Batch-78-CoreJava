package com.oops.inheritance2;

//interface is Blueprint to create classes.
//interface is contract between the client & Developers 
///interface tells what to do but not how to do.
public interface Loan {
	
	void hello();

	public abstract boolean isAadharValid();

	public abstract boolean isPanValid();

	public abstract boolean isPhoneValid();

	public abstract double getROI();

	public abstract int getCibilScore();

	public abstract int getAge();

	public abstract double getCustomerSalary();

}
