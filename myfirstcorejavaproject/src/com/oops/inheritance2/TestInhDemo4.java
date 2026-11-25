package com.oops.inheritance2;

class Vehicle {

	void hello() {

	}

}

class Person {
	void hello() {

	}
}

///Why java Does not support Multiple Inheritance ..? 
///Due Diamond problem with methods & Constructors.
///What is Diamond problem..? 
///Diamond problem define in two ways 
///1) With methods 
///2) with constructors 
///
////1) With methods : If the Two parent classes consist of same method, By using child class 
///object if we Parent classes method, which class method will execute is the ambiguity.
///So, To avoid such Ambiguities java does not support Multiple Inheritance.
///
///Counter Question ..? If I don't have same method then is it possible ..? 
///No !! By extending two classes itself is CE. 
///
///2) WIth constructors : 
///If The child class no-arg constructor by default calls the super() constructor, 
///If the child class extends multiple classes which class super() of constructor should call is the ambiguity 

//Multiple Inheritance is not possible with classes, 
//If we try to extends multiple Classes will get CE.
//CE : Syntax error on token ",", . expected
//class Test extends Vehicle, Person{
//	Test c = new Test();
//	c.hello();
//}

public class TestInhDemo4 {

	public static void main(String[] args) {
		System.out.println("main method started ");

	}
}
