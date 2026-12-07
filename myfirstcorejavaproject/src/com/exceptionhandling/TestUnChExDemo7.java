package com.exceptionhandling;

class TestA {

}

class TestB extends TestA {

}

public class TestUnChExDemo7 {

	public static void main(String[] args) {
		
		TestB t = new TestB();
		
		TestA a = new TestA();
		
		TestA a1 = new TestB();
		
		TestB t1 = (TestB) new TestA();

	}

}
