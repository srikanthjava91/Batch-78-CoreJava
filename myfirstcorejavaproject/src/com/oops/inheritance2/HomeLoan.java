package com.oops.inheritance2;

public class HomeLoan extends LoanImpl {

	void homeLoanDocInfo() {
		System.out.println("We have Received all the documents successfully !!");
	}

	/// -------------------------------------------------------	
	/*
	 * Method Overriding is one of the Concept from Polymorphism. Poly Means Many --
	 * morphism means forms. Creating methods in many forms based on your
	 * requirements will consider Polymorphism. Polymorphism is DIvided into Two
	 * types. i) Method Overriding or Dynamic Polymorphism Run-time Polymorphism or
	 * Late Binding
	 * 
	 * ii) Method Overloading or Static Polymorphism Compile-time Polymorphism or
	 * early Binding
	 */
	///-------------------------------------------------------	

	/*
	 * i) Method Overriding or Dynamic Polymorphism Override means : Whenever the
	 * child class is not happy or not satisfying with Parent class functionalities,
	 * create the same method in child class with different behavior will consider
	 * as MOR.
	 */

	///	If we want to achieve Method Overriding, We must need to follow 8 rules.
/// Rule1 : Method Signature must be same.
///	Note  : Method signature = method name + parameters but not return type.
///
///	Rule2 : Method return type must be same until Java 1.4 version.
/// From Java 1.5 onwards can use co-varient return types.
/// Note : Even after 1.5 version, 
///      If the Parent class method returns Primitive data types, 
///		 then the child class must return the same data type as return type.
///		But, If the Parent class method return Object data types, 
///	 	then the child class method no need to return the same data types 
///		we can use co-varient return types.
///
///		What is Co-varient return types..? 
///		If the Parent class method returns Object Data Types 
///		then, the child class method can return the same Data Type or 
///		it's sub type will consider as 	Co-varient return types.	
///
/////	Parent --> Number ----> child ---> Number/Integer/Byte/.....
///	    Parent ---> Object ---> Child ---> Number/ String ....or any 
///		Parent ---> String 	--> Child ---> String ....
///
///Rule3  : Method Access modifiers scope should not be reduced.
///Note : If the Parent method returns Highest scope, the Child method should not be lowest scope.
///Otherwise we will get CE : Cannot reduce the visibility of the inherited method from LoanImpl.
///ex: 	
///		If the Parent class method scope is public --> child class method scope must be public 
///		If the Parent class method scope is protected --> child class method scope can be protected/ public
///		If the Parent class method scope is default --> child class method scope can be default /protected /public  
///		If the Parent class method scope is private --> We cannot Override.
///  private < <default> < protected < public 
///
///Rule4 : private methods cannot override it into child class, Because the scope of private is Within the class.
///Note : If the Parent method is private, the same method we can write it into child class is not a problem until we use @Override.
///If we use @Override then it is Compile time Error.
///CE: The method info() of type HomeLoan must override or implement a supertype method
///
///Rule5 : static methods cannot override it into child class. 
///Because static methods are loading at class loading time but overriding is happening at Runtime object creation.
///
///Note : The parent class static methods can write it into child class will not give any errors until we use 
///@Override annotation  
///If we use @Override for static methods then it is Compile time Error.
///The method main(String[]) of type TestB must override or implement a supertype method
///Writing the same static method from parent to child will consider as Method Hiding.
///
///Rule 6 : final methods cannot override it into child class.
///Note : final is a keyword to stop Inheritance for classes, 
///								stop Method overriding for methods,
///								stop re-assiging the values of a variables.
///Note : If the class is final all methods inside that class final.
///       If the class is final all variables inside that class are not final.
///NOte : final methods can call in different class but we cannot override. 
///
///
///Rule 7 : Exception Handling 
///			If the Parent class method throws any exceptions 
///			   the child class no need to throws any Exceptions.
///			But, If the child class method throws any Exception 
///			then, the Parent class method must throw the same Exception or it's Parent Exception. 		
///
///Rule 8 : Abstract methods related 
///			If the Parent is interface or abstract class which may contain abstract methods
///			then the child class must override the abstract methods from Parent.
///		Similarly, If the class contains normal method, 
///		those normal methods can also override it as abstract methods 
///		if the child class is abstract.


	private void info(){
		System.out.println("Home Loan IMPL");
	}

	@Override
	public Integer welcome(String name)  throws Exception {
		System.out.println("Welcome to Vcube Bank  mr : " + name);
		return 100;
	}

	public static void main(String[] args) {
		System.out.println("Welcome to Vcube Home Loan Banking !!");

		HomeLoan hl = new HomeLoan();

		if (hl.getCibilScore() >= 300 && hl.getCibilScore() <= 900) {
			System.out.println("Your Cibil is good to go lets enter remianing details ");

			if (hl.getCustomerSalary() > 700000.00 && hl.getAge() > 25) {
				System.out.println("Good With Salary & Age deatils continue with personal Details ");

				if (hl.isAadharValid() && hl.isPanValid() && hl.isPhoneValid()) {
					System.out.println("Congrtulations !! Your loan got approved !!");
					System.out.println("Your Loan ROI is : " + hl.getROI());
					hl.homeLoanDocInfo();
				} else {
					System.out.println("Something went wrong Persnal Details !!");
				}
			} else {
				System.out.println("Salary is not sufficient to give Home Loan !!");
			}
		} else {
			System.out.println("Your CIBIL not good to take loan !! Loan got rejected ");
		}

	}

}
