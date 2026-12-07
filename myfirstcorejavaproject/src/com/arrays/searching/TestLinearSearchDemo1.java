package com.arrays.searching;

import java.util.Scanner;

public class TestLinearSearchDemo1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = { 7, 30, 45, 18, 1, 3, 4, 33, 10 };
		System.out.println("Enter a element to find : ");
		int key = sc.nextInt();// 7
		boolean status = false;

		for (int i = 0; i < arr.length; i++) {
			if(arr[i]== key) {
				System.out.println("Element found at index : " + i);
				status = true;
				break;
			}
		}
		
		
		if(!status) {
			System.out.println("Element not found !!");
		}
		

	}

}
