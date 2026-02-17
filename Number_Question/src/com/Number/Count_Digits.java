package com.Number;

public class Count_Digits {

	public static void main(String[] args) {
		int n=156;
		int count=0;
		while(n>0) {
			int d=n%10;
			count++;
			n=n/10;
			
		}
		System.out.println("The total digit in the given number is:"+count);
		

	}

}
