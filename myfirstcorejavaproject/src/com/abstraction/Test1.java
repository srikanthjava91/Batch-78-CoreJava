package com.abstraction;

public class Test1 extends TestAbs {
	
	Test1(){
		super();
	}

	@Override
	public void method1() {
		System.out.println("method1 called from Test1");
	}

	@Override
	public void method2() {
		System.out.println("method2 called from Test1");
	}

	@Override
	void welcome() {
		// TODO Auto-generated method stub
		
	}
}
