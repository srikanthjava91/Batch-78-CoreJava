package com.exceptionhandling;

import java.util.Scanner;

public class TestCustomExDemo1 {

	public static void main(String[] args)  {
		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter your age : ");
			int age = sc.nextInt();

			if (age > 18) {
				System.out.println("You are Eligible for Voting & Driving ...");
			} else {
				throw new SahithException("Babu niku inka time undi ra !!");
			}
		}
	}

}
