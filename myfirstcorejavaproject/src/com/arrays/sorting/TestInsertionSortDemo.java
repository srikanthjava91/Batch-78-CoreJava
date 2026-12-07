package com.arrays.sorting;

import java.util.Arrays;

public class TestInsertionSortDemo {

	public static void main(String[] args) {
		int[] arr = { 7, 4, 10, 3, 2, 1, 9 };

		int temp;

		for (int i = 1; i < arr.length; i++) {
			temp = arr[i];// 4
			int j = i;// 1

			while (j > 0 && arr[j - 1] > temp) {
				arr[j] = arr[j - 1];// 7
				j = j - 1;// 0
			}

			arr[j] = temp;
		}

		System.out.println(Arrays.toString(arr));

	}

}
