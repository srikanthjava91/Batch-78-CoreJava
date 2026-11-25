package com.oops.inheritance2;

interface Book {

	void javaInfo();

}

class J2se implements Book {

	@Override
	public void javaInfo() {
		System.out.println("Java is simple When you practice !!");
	}

	void java8Info() {
		System.out.println("Java 8 is more simple !!");
	}
}

//A class extends a class and also implements a interface will consider as Hybrid Inheritance.
//A combination of Multi-level & Hierarchical inheritance will  also consider as Hybrid Inheritance.
class J2EE extends J2se implements Book {

}

public class TestInhDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started !!");

		J2EE j = new J2EE();
		j.java8Info();
		j.javaInfo();
	}

}
