package com.Number;

public class Reverse_Number {

	public static void main(String[] args) {
		int n=7789;
		 while(n>0) {
			 int Last_digit=n%10;
			 System.out.print(Last_digit);
			 n=n/10;
		 }

	}

}
