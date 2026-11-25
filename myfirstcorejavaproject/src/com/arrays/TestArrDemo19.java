package com.arrays;

import java.util.Arrays;

//Time Complexity : O(n log n)
//Space Complexity : O(n)
public class TestArrDemo19 {

	public static void main(String[] args) {
		System.out.println("main method Started ");

		int[] arr = { 4, 3, 2, 1 };
		divide(arr);

		System.out.println("After Sorting : " + Arrays.toString(arr));

		System.out.println("main method ended ");
	}

	static void divide(int[] arr) {

		if (arr.length == 1) {
			return;
		}

		int[] left = new int[arr.length / 2];// 0 1 --> 4 & 3
		int[] right = new int[arr.length - left.length];// 0 1 --> 2 & 1

		int i;// 0 1 2 3

		for (i = 0; i < left.length; i++) {
			left[i] = arr[i];
		}

		for (int j = 0; j < right.length; j++) {
			right[j] = arr[i++];
		}

		divide(left);
		System.out.println("LEFT : " + Arrays.toString(left));

		divide(right);
		System.out.println("Right : " + Arrays.toString(right));

		// 4 & 3 --> 4 is left 3 is right
		merge(left, right, arr);

	}

	// 4 3 --> {3,4}
	static void merge(int[] l, int[] r, int[] arr) {

		int i = 0;
		int j = 0;
		int k = 0;

		while (i < l.length && j < r.length) {
			if (l[i] < r[j]) {
				arr[k++] = l[i++];
			} else {
				arr[k++] = r[j++];// 1 1
			}
		}

		while (i < l.length) {
			arr[k++] = l[i++];
		}

		while (j < r.length) {
			arr[k++] = r[j++];
		}

	}
}
