package com.recursion;
//Print Name N Times Using Recursion
public class Print_name5times {

	public static void main(String[] args) {

		printname(0);

	}
	static void printname(int n) {
		if (n == 5) {//Base Condition 
			return;
		}
		System.out.println("Ankita");
		printname(n + 1);//Recursive Call
	}

}
