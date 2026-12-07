package com.exceptionhandling;

///No exception of type Object can be thrown; 
///an exception type must be a subclass of Throwable
public class TestUnChExDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started !!");

		try {
			System.out.println("in try !!");
			System.out.println(10 / 0);//AE

//			System.out.println(10.5 / 0);//Infinity
//			System.out.println(10.5 / 0.0);//Infinity
//			System.out.println(10/0.0);//Infinity

			// System.out.println(0.0 / 0.0);//NaN
//			System.out.println(0 / 0.0);//NaN
//			System.out.println(0 / 0);// AE
//			System.out.println(0.0 / 10);

		} catch (ArithmeticException e) {
			System.err.println("in catch ");
//			System.err.println(e.getMessage());//Description 
//			System.err.println(e.toString());//Name + Description
//			e.printStackTrace(); //Name + Description+ location 
//			System.err.println(e);////Name + Description
		}

		System.out.println("main method ended !!");
	}

}
