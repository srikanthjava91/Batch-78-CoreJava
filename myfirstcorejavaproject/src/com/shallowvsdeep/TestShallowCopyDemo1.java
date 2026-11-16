package com.shallowvsdeep;

class Student extends Object implements Cloneable {
	int id;
	String name;

	Address address;

	public Student(int id, String name, Address address) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

	void studentInfo() {
		System.out.println("Student ID : " + id);
		System.out.println("Student Name : " + name);
		System.out.println("Student Address : " + address.city);
		System.out.println("************************");
	}

}

class Address {
	String city;

	public Address(String city) {
		super();
		this.city = city;
	}

}

public class TestShallowCopyDemo1 {

	public static void main(String[] args) throws CloneNotSupportedException {
		System.out.println("main method started ");
		Address address = new Address("Hyderabad");
		Student s1 = new Student(1, "Rohit", address);
		s1.studentInfo();

		Student s2 = (Student) s1.clone();
		s2.studentInfo();
		
		s2.id = 2;
		s2.name = "Rahul";
		s2.address.city = "Banglore";
		s2.studentInfo();
		s1.studentInfo();
		

		System.out.println("main method ended ");

	}

}
