package com.polymorphism;

//var-arg 
public class TestMOlDemo6 {

	public static void main(String[] args) {
		System.out.println("main method started !!");

		addition(10);
		addition(10, 20);
		addition(10, 20, 30);
		addition(10, 20, 30, 40);
		addition(10, 20, 30, 40, 50);
		addition(10, 20, 30, 40, 50, 60);
		addition(10, 20, 30, 40, 50, 60, 70);
		addition(10, 20, 30, 40, 50, 60, 70, 80);
		addition(10, 20, 30, 40, 50, 60, 70, 80, 90);
		addition(10, 20, 30, 40, 50, 60, 70, 80, 90, 100);
	}

	// var arg method
	//var arg must be the last parameter 
	private static void addition(int... values) {
		int sum = 0;
		for (int i : values) {
			sum = sum + i;
		}
		System.out.println("sum is :  " + sum);
	}

}
