package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class TestArrDemo14 {

	public static void main(String[] args) {
		int[][] arr = new int[2][];// 0 1

		Scanner sc = new Scanner(System.in);

		arr[0] = new int[2];// 0 1 2
		arr[1] = new int[2];// 0 1 2

		System.out.println("elements : ");
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				arr[i][j] = sc.nextInt();
			}
		}

		// 00 01 02
		// 10 11 12

//		for (int[] a1 : arr) {
//			for (int a : a1) {
//				System.out.print(a + " ");
//			}
//			System.out.println();
//		}
		
		System.out.println(Arrays.toString(arr[0]));
	}
}
