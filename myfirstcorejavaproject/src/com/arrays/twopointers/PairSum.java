package com.arrays.twopointers;

import java.util.Scanner;

public class PairSum {

	static void targetSum(int[] arr, int target) {
		int left = 0;
		int right = arr.length - 1;

		while (left < right) {

			int sum = arr[left] + arr[right];

			if (sum == target) {
				System.out.println(arr[left] + " --> " + arr[right] + " at index of " + left + ", " + right);
				return;
			} else if (sum < target) {
				left++;
			} else {
				right--;
			}

		}

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = { 1, 2, 4, 6, 8, 9 };
		System.out.println("Enter Target Sum  ");
		int target = sc.nextInt();// 15
		targetSum(arr, target);
	}

}
