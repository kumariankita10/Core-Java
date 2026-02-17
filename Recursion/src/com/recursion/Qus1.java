package com.recursion;

public class Qus1 {

	public static void main(String[] args) {
		print(1);

	}

	static void print(int n) {
		// Base case
		if (n == 5) {
			System.out.println(n);
			return;
		}
		System.out.println(n);
		// Recursively Call the function
		print(n + 1);
	}

}
