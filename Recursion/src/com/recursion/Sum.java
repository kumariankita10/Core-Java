package com.recursion;
//Given an integer N, return the sum of first N natural numbers. 
public class Sum {

	 public static void main(String[] args) {
		System.out.println(sum(5));
	}

	
	 static int sum(int n) {
		 if(n<1) {
			 return 0;
		 }
		 sum(n-1);
		 return n+sum(n-1);
	}
        
}
