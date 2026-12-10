package com.arrays.twopointers;

import java.util.Scanner;

public class SlidingWindowSum {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int[] users = { 10, 20, 30, 40, 50, 60, 70 };
		System.out.println("Enter Window size : ");
		int days = sc.nextInt();// 3
		int windowSum = 0;
		int avg = 0;

		for (int i = 0; i < days; i++) {
			windowSum = windowSum + users[i];// 10 + 20 + 30 = 60
		}

		avg = windowSum / days;
		System.out.println("The First Window SUm is : " + windowSum);// 60
		System.out.println("Avg of First 3 Days : " + avg);

		for (int i = 1; i <= users.length - days; i++) {
			windowSum = windowSum - users[i - 1];// 50
			windowSum = windowSum + users[i + days - 1];
			System.out.println("Total users Visited :  " + windowSum);
			avg = windowSum / days;
			System.out.println("Avg is : " + avg);
		}

	}

}
