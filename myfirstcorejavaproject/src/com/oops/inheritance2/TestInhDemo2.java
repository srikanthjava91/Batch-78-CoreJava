package com.oops.inheritance2;

//One class consist of multiple children's will consider as 
//Hierarchical Inheritance 
class Human {

	void eat() {
		System.out.println("Human's can eat by using hands !!");
	}

	void sleep() {
		System.out.println("Human's can sleep atleast 8 hrs per day !!");
	}

}

class Employee extends Human {
	@Override
	void sleep() {
		System.out.println("Employees can work 18hr per day !! and sleep only 6hrs per day ");
	}
}

class Student extends Human {
	@Override
	void sleep() {
		System.out.println("Student's can sleep 6 hrs ");
		System.out.println("Most of students are studios & preparing minimum 18hr per day ");
	}
}

//Driver class 
public class TestInhDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		Student s1 = new Student();
		s1.sleep();
		s1.eat();

	}

}
