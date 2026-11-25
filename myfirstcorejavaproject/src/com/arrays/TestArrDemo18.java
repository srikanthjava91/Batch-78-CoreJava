package com.arrays;

import java.util.Arrays;

public class TestArrDemo18 {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 1, 2 };
		int[] result = Arrays.stream(arr).distinct().toArray();
		System.out.println(Arrays.toString(result));
	}
}
