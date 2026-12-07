package com.arrays.twopointers;

import java.util.Scanner;

public class StrPalindrome {

	// madam
	static boolean isPalin(String str) {
		boolean status = true;

		int left = 0;
		int right = str.length() - 1;

		while (left < right) {

			if (str.charAt(left) != str.charAt(right)) {
				status = false;
				break;
			}

			left++;
			right--;
		}

		return status;

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String ");
		String str = sc.next().toLowerCase();
		boolean status = isPalin(str);

		if (status) {
			System.out.println("The Given String Palindrome !!");
		} else {
			System.out.println("The Given String is not Palindrome !!");
		}

	}

}
