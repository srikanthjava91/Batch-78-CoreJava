package com.abstraction;

public class Dog implements Animal {
	
	@Override
	public void sleep(){
		System.out.println("Dogs won't sleep at night's & helps villages or city or streets ");
	}

	@Override
	public void sound() {
		System.out.println("Dog sounds like Bow Bow !!");
	}

	@Override
	public void eat() {
		System.out.println("Dogs can eat anything !! No limts ");
	}

	@Override
	public void walk() {
		System.out.println("Dog can walk and also run like anything !!");
	}

}
