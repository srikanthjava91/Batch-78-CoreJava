package com.polymorphism;

public class TestMOlDemo4 {

	void main(String[] args) {
		System.out.println("main method started !!");

//		info(null);

		welcome("Srikanth");

		System.out.println("main method ended !!");
	}

//	String welcome(String s) {
//		return s;
//	}

	void welcome(String s) {
		System.out.println(s);
	}

	void info(Integer o) {
		System.out.println("Integer method called ");
	}

	void info(String s) {
		System.out.println("string method called ");
	}

	void info(Object o) {
		System.out.println("Object method called ");
	}
}
