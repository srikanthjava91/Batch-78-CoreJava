package com.abstraction;

//Cat Is a Animal
public class Cat implements Animal {

	@Override
	public void sound() {
		System.out.println("Cat sounds like Meow Meow !!");
	}

	@Override
	public void eat() {
		System.out.println("Cat can eat rat !!");
	}

	@Override
	public void walk() {
		System.out.println("Cat can walk like Cat-Walk ");
	}
}
