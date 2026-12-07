package com.exceptionhandling;

public class TestUnChExDemo6 {

	public static void main(String[] args) {
		System.out.println("main method started !!");

		try {
			int a = 100;
			int b = 0;
			int c = a / b;

			String str = "Java is simple";
			System.out.println(str.charAt(c));
			System.out.println("Hello !!");
		} catch (StringIndexOutOfBoundsException e) {
			System.err.println(e.getMessage());
		} catch (ArithmeticException e) {
			System.err.println(e.getMessage());
		}

		System.out.println("main method ended !!");
	}
}
