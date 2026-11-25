package com.oops.inheritance2;

//Implicit Single Inheritance 
class Animal {
	
	void sound() {
		System.out.println("Animals cannot talk but can sound !!");
	}

	void walk() {
		System.out.println("Animals can walk and also can run ");
	}
}

//Single Inheritance
//one class extends only one class will consider as SI.
class Dog extends Animal {

	@Override
	void sound() {
		System.out.println("Dogs can sound like Bow Bow !!");
	}
}

//Multi-Level Inheritance other class, 
//that another class extends one more class and so on will consider as Multi-Level Inheritance 
//one class extends an
class BabyDog extends Dog {

	@Override
	void sound() {
		System.out.println("Baby Dog can sound uff uff ");
	}

}

//Driver class
public class TestInhDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		BabyDog d = new BabyDog();
		d.sound();
		d.walk();
		System.out.println(d.hashCode());
		
		Dog d1 = new Dog();
		d1.sound();
		
		System.out.println("main method ended ");
	}

}
