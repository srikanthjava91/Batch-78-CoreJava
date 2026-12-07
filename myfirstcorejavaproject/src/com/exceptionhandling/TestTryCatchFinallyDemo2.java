package com.exceptionhandling;

public class TestTryCatchFinallyDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		try {
			System.out.println("in try !!");
			System.out.println(10 / 0);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			System.out.println("in finally !!");
		}

		System.out.println("main method ended ");
	}

}
