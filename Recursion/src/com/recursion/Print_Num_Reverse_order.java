package com.recursion;

public class Print_Num_Reverse_order {

	public static void main(String[] args) {
		
    print_rev(5);
	}
	static void print_rev(int n) {
		if(n==0) {
			return;
		}
		System.out.println(n);
		  print_rev(n-1);
	}

}
