package com.polymorphism;

//byte short int long float  --> Auto- promotion
//char --> int 
//int --> char
public class TestMOLDemo2 {

	public static void main(String[] args) {

		TestMOLDemo2 t = new TestMOLDemo2();
		t.add();
		t.add(10);
		t.add(100);// int cannot convert character while calling methods
		t.add('A');// char can convert to int

	}

	void add(int a) {
		System.out.println("no-arg int  add method called !!");
	}

	void add() {
		System.out.println("no-arg add method called !!");
	}

//	void add(int a) {
//		System.out.println("one-arg int add method called !!");
//	}
//	
//	void add(long a) {
//		System.out.println("one-arg long add method called !!");
//	}

//	void add(double a) {
//		System.out.println("one-arg double add method called !!");
//	}

//	void add(float a) {
//		System.out.println("one-arg float add method called !!");
//	}

//	void add(char a) {
//		System.out.println("one-arg char add method called !!");
//	}
//	
}
