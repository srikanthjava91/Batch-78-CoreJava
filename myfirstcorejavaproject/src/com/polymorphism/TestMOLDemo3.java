package com.polymorphism;

public class TestMOLDemo3 {

	void main(String[] args) {

//		The method addition(int, float) is ambiguous for the type TestMOLDemo3
//		addition(10, 20);

	}

	void addition(int a, int b) {
		System.out.println("method int a & int b called");
	}

	void addition(int a, float b) {
		System.out.println("method int a & float b called");
	}

	void addition(float a, float b) {
		System.out.println("method float a & float b called");
	}

	void addition(float a, int b) {
		System.out.println("method float a & int b called");
	}

}
