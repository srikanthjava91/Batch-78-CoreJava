package com.abstraction;

public abstract class TestAbs implements TestIn1 {

	final static int a = 10;
	int x = 00;

	// instance block
	{
		System.out.println("instance block !!");
	}

	// static block
	static {
		System.out.println("sttaic block ");
	}

	// constructor
	TestAbs() {
		System.out.println("no-arg Constructor called ");
	}

//	abstract methods
	abstract void welcome();

	// Concrete methods
	void method6() {
		System.out.println("Concrete method from abstract class !!");
	}

	@Override
	public void method1() {
		// TODO Auto-generated method stub

	}

	@Override
	public void method2() {
		// TODO Auto-generated method stub

	}

	@Override
	public void method3() {
		System.out.println("method3 called from TestAbs");
	}

	@Override
	public void method4() {
		// TODO Auto-generated method stub

	}

	@Override
	public void method5() {
		// TODO Auto-generated method stub

	}

}
