package com.abstraction;

import java.sql.SQLException;

public class TestAnimal {

	public static void main(String[] args) throws SQLException {
		System.out.println("Welcome to Animal Park !!");

//		List<Integer> l = new ArrayList<>();
//		l.add(10);
//		Connection con = DriverManager.getConnection("");
//		con.createStatement();

		System.out.println("cat info ****************");
		Animal c = new Cat();
		c.eat();
		c.walk();
		c.sound();
		c.sleep();
		c.run();
		Animal.breath();
//		This static method of interface Animal can only be accessed as Animal.breath
//		c.breath();

		System.out.println("Dog Info **************");
		Animal d = new Dog();
		d.eat();
		d.walk();
		d.sound();
		d.sleep();
		d.run();
		Animal.breath();

		System.out.println("Monkey Info *******************");
		Animal m = new Monkey();
		m.eat();
		m.walk();
		m.sound();
		m.sleep();
		m.run();
		Animal.breath();

	}

}
