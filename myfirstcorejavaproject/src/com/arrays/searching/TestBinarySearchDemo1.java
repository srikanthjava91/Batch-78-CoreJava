package com.arrays.searching;

import java.util.Scanner;

public class TestBinarySearchDemo1 {

	static int binarySearch(int[] arr, int key) {
		int low = 0;
		int high = arr.length - 1;

		while (low <= high) {
			int mid = low + (high - low) / 2;// 3

			if (arr[mid] == key) {
				return mid;
			} else if (key < arr[mid]) {
				high = mid - 1;
			} else {
				low = mid + 1;
			}

		}

		return -1;
	}

	public static void main(String[] args) {

		int[] arr = { 10, 20, 30, 40, 50, 60, 70 };
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a element to find : ");
		int key = sc.nextInt();

		int index = binarySearch(arr, key);
		System.out.println("The element found at index : " + index);

	}

}
