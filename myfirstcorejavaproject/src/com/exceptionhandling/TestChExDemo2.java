package com.exceptionhandling;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

//FileNotFoundException
//Read the content from the file to console !!
//Unhandled exception type FileNotFoundException
//Scenario 1: When we create an Object of FileReader
//Scenario 2 : When the file is not available..!! 
//Exception in thread "main" 
//java.io.FileNotFoundException: C:\Users\srknt\Srikanth Java\test\hello12.txt 
//(The system cannot find the file specified)
public class TestChExDemo2 {

	public static void main(String[] args) throws IOException, InterruptedException {
		System.out.println("main method started !!");

//		Unhandled exception type FileNotFoundException
		FileReader fr = new FileReader("C:\\Users\\srknt\\Srikanth Java\\test\\hello123.txt");

		int i = fr.read();// Unhandled exception type IOException

		while (i != -1) {
			System.out.print((char) i);
			i = fr.read();// Unhandled exception type IOException
			Thread.sleep(100);
		}

		System.out.println();
		System.out.println("main method ended !!");
	}
}
