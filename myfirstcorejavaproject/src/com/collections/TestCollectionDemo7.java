package com.collections;

import java.util.ArrayList;
import java.util.Collection;

//Convert Collections into an Array ..? 
public class TestCollectionDemo7 {

	public static void main(String[] args) {
		Collection<String> names = new ArrayList<>();
		names.add("Srikanth");
		names.add("Rahul");
		names.add("Rohit");
		names.add("Ravindra");
		names.add("Balu");
		names.add("Hardhik");

		Object[] objs = names.toArray();
		for (Object o : objs) {
			System.out.println(o);
		}
		
		System.out.println("------------------");
		
		String[] strList = names.toArray(new String[names.size()]);
		for (String o : strList) {
			System.out.println(o);
		}

	}

}
