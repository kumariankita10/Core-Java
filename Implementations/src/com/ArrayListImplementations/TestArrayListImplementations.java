package com.ArrayListImplementations;

import java.util.ArrayList;

public class TestArrayListImplementations {

	public static void main(String[] args) {
		MyArrayList a = new MyArrayList();
		a.add(10);
		a.add(20);
		a.add(30);
		a.add(40);
		a.add(50);

		a.display();
		System.out.println(a.size());
		System.out.println(a.isEmpty());
		// a.remove(2);
		// a.display();
		a.add(4, 9);

		a.display();
		System.out.println(a.get(4));

	}

}
