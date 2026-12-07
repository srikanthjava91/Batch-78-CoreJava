package com.arrays.prefix;

import java.util.Arrays;
import java.util.Scanner;

public class TestPrefixDemo1 {

	public static void main(String[] args) {

		int[] arr = { 2, 4, 6, 8, 10 };
		int[] prefix = new int[arr.length];// 5 --> 0 1 2 3 4
		System.out.println(Arrays.toString(arr));

		prefix[0] = arr[0];// 2

		for (int i = 1; i < arr.length; i++) {
			prefix[i] = prefix[i - 1] + arr[i];
		}
		System.out.println(Arrays.toString(prefix));// 2 6 12 20 30

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter left number : ");
		int l = sc.nextInt();

		System.out.println("Enter right number : ");
		int r = sc.nextInt();

		int sum = 0;

		if (l == 0) {
			sum = prefix[r];// 20
		} else {
			sum = prefix[r] - prefix[l - 1];
		}

		System.out.println("Sum of Ranges " + sum);

	}
}
