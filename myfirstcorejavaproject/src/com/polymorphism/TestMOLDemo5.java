package com.polymorphism;

import java.util.Scanner;

//WAP to print areas of Triangle, Rectangle, Square, Circle !!
//Triangle : 0.5 base * height
public class TestMOLDemo5 {

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("enter a Base :");
		double base = sc.nextDouble();
		System.out.println("enter a Height :");
		double height = sc.nextDouble();
		System.out.println("Traingle Area : " + findArea(base, height));

		System.out.println("Enter radius: ");
		double r = sc.nextDouble();
		System.out.println("Circle Area : " + findArea(r));

		sc.close();

	}

	double findArea(double b, double h) {
		return 0.5 * b * h;
	}

	double findArea(double radius) {
		return Math.PI * radius * radius;
	}

}
