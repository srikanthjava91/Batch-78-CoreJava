package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo4 {

	public static void main(String[] args) {

		Collection<String> names = new ArrayList<>();
		names.add("Srikanth");

		if (names.isEmpty()) {
			names.add("Abhisheik");
			names.add("Sooryavamsi");
			names.add("Shreyash");
		}

		System.out.println(names);

		System.out.println("--------------------------");

		Collection<String> c1 = new ArrayList<>();// []
		c1.add("A");
		c1.add("B");// 96*31 + 66 =
		System.out.println(c1.hashCode());

		Collection<String> c2 = new ArrayList<>();// []//hash is 1 here
		c2.add("AB");
		System.out.println(c2.hashCode());// 1 *31 + 65 = cal*31 + 66

		System.out.println("AB".hashCode());// hash is 0 here --> 0 *31 + 65 = cal*31 + 66

	}

}
