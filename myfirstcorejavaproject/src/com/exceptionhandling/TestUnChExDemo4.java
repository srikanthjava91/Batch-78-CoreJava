package com.exceptionhandling;

import java.util.Scanner;

public class TestUnChExDemo4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number : ");
		int a = sc.nextInt();

		System.out.println("Enter another numbers : ");
		int b = sc.nextInt();

		String name = null;

		try {
			System.out.println("in try ");
			System.out.println(a / b);
			System.out.println(name.toCharArray());
		} catch (ArithmeticException | NullPointerException e) {
			System.err.println("in catch of AE or NE ");
		} catch (Exception ne) {
			System.err.println("in catch of E  ");
		}
	}
}
