package com.abstraction;

public class Monkey implements Animal {

	// Default methods are allowed only in interfaces.
	// but, we can override in classes.
	@Override
	public void run() {
		System.out.println("MMonkey can also Jump !!");
	}

	@Override
	public void sound() {
		System.out.println("kichhhh kichhhh");
	}

	@Override
	public void eat() {
		System.out.println("Monkey can eat banana's likely!!");
	}

	@Override
	public void walk() {
		System.out.println("Monkey can walk and also can jump !!");
	}

}
