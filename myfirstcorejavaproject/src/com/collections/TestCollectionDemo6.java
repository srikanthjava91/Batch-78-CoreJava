package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo6 {

	public static void main(String[] args) {

		Collection<String> names = new ArrayList<>();
		names.add("Srikanth");
		names.add("Rahul");
		names.add("Rohit");
		names.add("Ravindra");
		names.add("Balu");
		names.add("Hardhik");

		Collection<String> names1 = new ArrayList<>();
		names1.add("Sri");
		names1.add("Rahul K L ");
		names1.add("Rohit Sharma");
		names1.add("Ravindra Jadeja");
		names1.add("Hardhik PAndya");

		Collection<String> allNames = new ArrayList<>();
		allNames.addAll(names);
		allNames.addAll(names1);

		names.remove("Balu");// Srikanth Rahul Rohit Ravindra Hardhik
//		names.removeAll(names);
		System.out.println(allNames);

//		allNames.clear();
		allNames.removeAll(names);
		System.out.println(allNames);

		// length vs length() vs size()
		System.out.println(allNames.size());

	}

}
