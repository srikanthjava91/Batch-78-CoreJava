package com.exceptionhandling;

import java.io.File;
import java.io.IOException;

public class TestExDemo5 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started ");
		hello();
		System.out.println("main method ended ");
	}

	public static void hello() throws IOException {
		File f = new File("C:\\Users\\srknt\\Srikanth Java\\test\\123.txt");
		f.createNewFile();
	}

}
