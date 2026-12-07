package com.exceptionhandling;

public class TestUnChExDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		String str1 = "Srikanth";
		System.out.println(str1.length());// 8

		String str2 = "null";
		System.out.println(str2.length());// 4

		try {
			String str3 = "";
			System.out.println(str3.length());// null dot any operation is NPE

		} catch (NullPointerException e) {
//			e.printStackTrace();
			System.err.println(e.getMessage());
		}

		System.out.println("main method started ");
		System.out.println("main method started ");
		System.out.println("main method started ");

	}

}
