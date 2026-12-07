package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

//Whenever, we use only try then will get CE like below.
//Syntax error, insert "Finally" to complete TryStatement
public class TestUnChExDemo1 {

	public static void main(String[] args) {
		System.out.println("mian method started !!");
		Scanner sc = new Scanner(System.in);

		try {

			System.out.println("Enter a number : ");
			int a = sc.nextInt();

			System.out.println("Enter b number : ");
			int b = sc.nextInt();

			System.out.println(a / b);
		} catch (ArithmeticException e) {
			System.err.println("in catch of AE ");
			e.printStackTrace();
		} catch (InputMismatchException e) {
			System.err.println("in catch of IME ");
			e.printStackTrace();
		}
		System.out.println("Good morning !!");
		System.out.println("Have a Good day   !!");
		System.out.println("All the best  !!");
	}
}
