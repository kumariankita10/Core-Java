package com.Number;

public class Palindrome_Number {

	public static void main(String[] args) {
		int n=121;
		int temp=n;
		int res=0;
		while(n>0) {
			int d=n%10;
			res=(res*10)+d;
			n=n/10;
		}
		if(temp==res) {
			System.out.println("Palindrome");
		}else {
			System.out.println("Not Palindrome");
		}

	}

}
