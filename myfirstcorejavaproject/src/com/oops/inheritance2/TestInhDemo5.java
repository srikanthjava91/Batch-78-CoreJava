package com.oops.inheritance2;

class TestA1 {

}

class TestB1 {
	TestB1() {
		System.out.println("TestB constructor called ");
	}
}

class TestC1 extends TestB1 {
	TestC1() {
		super();
		System.out.println("TestC constructor called ");
	}
}

public class TestInhDemo5 {

	public static void main(String[] args) {
		System.out.println("main method strated ");
		
		TestC1 t = new TestC1();
		
		System.out.println("main method ended ");
	}
}
