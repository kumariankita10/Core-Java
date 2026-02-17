package com.recursion;

import java.util.Scanner;

public class Prime {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First Number::");
		int n = sc.nextInt();
		range(n);
//		System.out.println("Enter Last Number::");
//		int n1 = sc.nextInt();
//		for (int i = n; i <= n1; i++) {
//			if (isPrime(i, i / 2)) {
//				System.out.println(i + " isPrime ");
//			}
//		}
		System.out.println(isPrime(n,n/2));

	}

	static boolean isPrime(int n, int i) {
		if (i == 1) {
			return true;
		}
		if (n % i == 0) {
			return false;
		}
		return isPrime(n, i - 1);

	}

	public static void range(int n) {
		if (n > 100) {
			return;

		}
		if (isPrime(n, n / 2)) {
			System.out.println(n + " is prime ");
		}
		range(n + 1);
	}

}
