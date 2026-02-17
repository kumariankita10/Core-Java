package phase_1;

import java.util.Scanner;

public class Qus8 {
//Take a temperature value and print “Cold”, “Warm”, or “Hot” using range conditions
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Temperature:");
		int temp = sc.nextInt();

		if (temp > 30) {
			System.out.println("Hot !!");
		} else if (temp>=20 && temp<=30) {
			System.out.println("Warm");
		} else {
			System.out.println("Cold");
		}

	}

}
