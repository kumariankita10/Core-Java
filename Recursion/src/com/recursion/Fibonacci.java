package com.recursion;

public class Fibonacci {

	public static void main(String[] args) {
		
		 int res=fib(6);
		System.out.println(res);

	}
     static int fib(int i) {
	   if(i<2) {
		   return i;
	   }
	   return fib(i-1)+fib(i-2);
     }
   } 
     

