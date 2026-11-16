package com.arrays;

public class TestArrDemo15 {

	public static void main(String[] args) {

//		int[][][] arr = new int[3][4][5];

		int[][][] arr = { { { 1, 2, 3 }, { 4, 5 }, { 6 } }, { { 7, 8, 9 }, { 10, 11 } } };

//		System.out.println(arr.length);
//		System.out.println(arr[0].length);
//		System.out.println(arr[0][0].length);

//		arr[0][0][0] = 10;
//		arr[1][1][1] = 20;
//		arr[2][2][2] = 30;

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				for (int k = 0; k < arr[i][j].length; k++) {
					System.out.print(arr[i][j][k] + " ");
				}
				System.out.println();
			}
			System.out.println();
		}

//		for (int[][] a2 : arr) {
//			for (int[] a1 : a2) {
//				for (int a : a1) {
//					System.out.print(a + "  ");
//				}
//				System.out.println();
//			}
//			System.out.println();
//		}

	}
}
