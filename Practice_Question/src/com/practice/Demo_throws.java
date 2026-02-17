package com.practice;

public class Demo_throws {

	public static void main(String[] args) throws ArithmeticException {
		 int n=10;
		 
		 try {
			System.out.println(10/0);
			 
		 }
		 catch(Exception e){
			 System.out.println("Cannot Divide by Zero");
		 }

	}

}
