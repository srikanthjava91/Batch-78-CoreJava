package com.abstraction;

interface In1 {
	void method1();

	void method2();

	default void hello() {
		System.out.println("Hello from In1 ");
	}
}

interface In2 {
	void method2();

	void method3();

	default void hello() {
		System.out.println("Hello from In1 ");
	}
}

interface In3 extends In2, In1 {

	@Override
	default void hello() {
		In1.super.hello();
	}
}

class TestIn implements In3 {

	@Override
	public void method1() {
		System.out.println("method1 called ");
	}

	@Override
	public void method2() {
		System.out.println("method2 called ");
	}

	@Override
	public void method3() {
		System.out.println("method3 called ");
	}

	@Override
	public void hello() {
		In3.super.hello();
	}

}

public class TestMulitplInhDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started !!");

		In3 t1 = new TestIn();
		t1.method1();
		t1.method2();
		t1.method3();
		System.out.println("main method ended !!");
	}

}
