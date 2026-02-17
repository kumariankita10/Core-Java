package com.Number;

public class Armstrong_Number {

	public static void main(String[] args) {
		int n = 153;
		int temp = n;
		int sum = 0;
		while (n > 0) {
			int d = n % 10;
			sum = sum + (d * d * d);
			n = n / 10;

		}
		if (temp == sum) {
			System.out.println("Armstrong");

		} else {
			System.out.println("Not Armsrtong");
		}

	}

}
