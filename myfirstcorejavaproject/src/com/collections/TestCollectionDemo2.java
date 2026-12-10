package com.collections;

import java.util.ArrayList;
import java.util.Collection;


//add addAll clean contains conatinsAll 
//remove removeAll 
public class TestCollectionDemo2 {

	public static void main(String[] args) {

		Collection<String> boys = new ArrayList<>();

		boys.add("Vivek");
		boys.add("Shiva");
		boys.add("Vinay");
		boys.add("Ravindra");
		boys.add("Balu");
		boys.add("Abhishay");
		boys.add("Manoj");

		System.out.println(boys);

		Collection<String> girls = new ArrayList<>();
		girls.add("Shivani");
		girls.add("Divya");
		girls.add("Sinduja");
		girls.add("Mavya");
		girls.add("Saritha");
		girls.add("Harika");
		girls.add("Khyathi");

		System.out.println(girls);

		Collection<String> students = new ArrayList<>();

		///		Adds all of the elements in the specified collection to this collection
		students.addAll(boys);
		students.addAll(girls);

//		boys.clear();/// Removes all of the elements from this collection.
//		System.out.println(boys);
		System.out.println(students);

		Collection<String> kids = new ArrayList<>();// []
		kids.add("advaith");

		System.out.println(students.contains("Shiva"));// false

//		Returns true if this collection contains all of the elements 
//		in the specified collection.
		System.out.println(students.containsAll(boys));
		System.out.println(students.containsAll(kids));// true

	}

}
