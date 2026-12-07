package com.exceptionhandling;

public class TestTryCatchFinallyDemo3 {

	public static void main(String[] args) {
		try {
			System.out.println("in try");
			System.out.println(10 / 2);
			System.exit(0);// Initiates the Runtime##shutdown shutdown sequence of the Java Virtual
							// Machine.
		} catch (Exception e) {
			System.out.println("in catch");
			System.out.println(e.getMessage());
		} finally {
			System.out.println("in finally");
		}
	}
}
