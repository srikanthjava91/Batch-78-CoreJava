package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class TestArrDemo20 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter how many time you want to rotate : ");
		int r = sc.nextInt();

		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8 };

		rotationalArray(arr, r);
		System.out.println("After Rotation : " + Arrays.toString(arr));
	}

	static void rotationalArray(int[] arr, int r) {
		int start = 0;// 0
		int end = arr.length - 1;// 7
		r = r % arr.length;

		// Step 1
		reverseArray(arr, start, end);

		// Step 2:
		reverseArray(arr, start, r - 1);

		// Step 2:
		reverseArray(arr, r, end);
	}

	static void reverseArray(int[] arr, int start, int end) {
		int temp = 0;
		// 0 < 7 --> 8 2 3 4 5 6 7 1
		// 1< 6 --> 8 7 3 4 5 6 2 1
		// 2 < 5 --> 8 7 6 4 5 3 2 1
		// 3 < 4 --> 8 7 6 5 4 3 2 1
		// 4 < 3 --> false
		while (start < end) {
			temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			start++;
			end--;

		}

	}
}
