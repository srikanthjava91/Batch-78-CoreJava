package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class TestCollectionDemo5 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		Collection<String> names = new ArrayList<>();
		names.add("Srikanth");
		names.add("Rahul");
		names.add("Rohit");
		names.add("Ravindra");
		names.add("Jadeja");
		names.add("Hardhik");

		///		System.out.println(names);
		/// for each loop can help to represent the values one after another like below.
//		for (String name : names) {
//			System.out.println(name);
//		}
		
//		for(int i =0;i<names.size();i++) {
//			System.out.println(names[i]);
//		}

		//Iterator is the Universal Cursor 
		Iterator<String> itr = names.iterator();
		while (itr.hasNext()) {
//			System.out.println(itr.next());
			String nm = itr.next();
			if (nm.equals("Hardhik")) {
				itr.remove();
			}
		}

		System.out.println(names);

	}
}
