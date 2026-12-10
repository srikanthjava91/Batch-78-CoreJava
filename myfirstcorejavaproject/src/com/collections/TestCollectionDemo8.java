package com.collections;

class Student {

}

public class TestCollectionDemo8 {

	public static void main(String[] args) {

		Student s1 = new Student();
		Object[] objs = new Object[10];

		objs[0] = "Srikanth";
		objs[1] = 100;
		objs[2] = 200.5;
		objs[3] = 200.5F;
		objs[4] = 200L;
		objs[5] = s1;

		for (Object o : objs) {
			System.out.println(o);
		}

	}

}
