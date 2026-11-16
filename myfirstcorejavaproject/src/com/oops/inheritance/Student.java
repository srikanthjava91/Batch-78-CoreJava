package com.oops.inheritance;

//Implicit Single Inheritance 
//Here, Student class extends Object class 
//In Java, Every class extends Object class whether we give explicitly or not.
public class Student {

	public static void main(String[] args) {

		Student s = new Student();

		int a = 0x2b2fa4f7;// Hexa-Decimal representation of Object
		System.out.println(a);

		System.out.println(s.hashCode());
		System.out.println(s);

//		Returns a string representation of the object.
		System.out.println(s.toString());
	}

}
