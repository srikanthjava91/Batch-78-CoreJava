package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestCollectionDemo9 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		List<String> names = new ArrayList<>();
		names.add("Abhisheik Sharma");
		names.add("Vaibhav Sooryavansi ");

		names.add("Shubman Gill");
		names.add("Surya Kumar Yadhav");
		names.add("Tilak Varma");
		names.add("Shreyash Iyer");

		names.add(2, "Axer Patel");
		names.add(3, "Harshdeep");
		System.out.println(names);

	}

}
