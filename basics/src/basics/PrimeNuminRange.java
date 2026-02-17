package basics;

import java.util.*;

public class PrimeNuminRange {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the First Number:");
		int n = sc.nextInt();
		System.out.println("Enter the Last Number:");
		int n1 = sc.nextInt();
		for (int num = n; num < n1; num++) {
			if (isPrime(num)) {
				System.out.print(num + " ");

			}
		}
	}

	public static boolean isPrime(int number) {
		if (number <= 1) {
			return false;
		}
		for (int i = 2; i <= number / 2; i++) {
			if (number % i == 0)
				return false;

		}
		return true;

	}

}
