package com.recursion;

public class Count {
	public static void main(String[] args) {
		
	   print(0);
		
		
	}
	static void print(int count) {
	 if(count==3) {
		 return;
		}
	   System.out.println(count);
	   print(count+1);
	}
}
