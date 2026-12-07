package com.exceptionhandling;

import java.io.File;
import java.io.IOException;

//For Every Checked Exceptions, There are two Scenarios 
//ex: IOException 
//Scenario 1: Whenever Compiler Checks --> createNewFile()
//Scenario 2: When you will get Runtime Exception --> 
//java.io.IOException: The system cannot find the path specified
//at java
public class TestChExDemo1 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method strated ");
		System.out.println(10 / 0);

		File f = new File("D:\\Users\\srknt\\Srikanth Java\\test\\hello234.pdf");

		try {
			f.createNewFile();// Unhandled exception type IOException
		} catch (IOException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

///		throws is the keyword to satisfy the compiler when we have Checked Exception..
///     what is the Difference between try catch vs throws ..? 
///		Whenever you are looking for graceful termination then go for try catch blocks.
///		If you are looking for just satisfy the compiler then go for throws.
///
///		Can we use throws for Un-checkedExceptions..? 
///		Yes !! But there is no impact
///
///    Note : If any method throws Exception, the called method must throw the same Exception 
///    is the concept called Exception Propagation.
///
//		f.createNewFile();

		System.out.println("main method ended ");
		System.out.println("main method ended ");
		System.out.println("main method ended ");
	}
}
