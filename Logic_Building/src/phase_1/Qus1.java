package phase_1;

import java.util.Scanner;

//Take a number and print whether it’s positive, negative, or zero.

public class Qus1 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("The Given Number is:");
		int n=sc.nextInt();
		if(n<0) {
			System.out.println("Number is Negative");
		}
		else if(n>0) {
			System.out.println("Number is Positive");
		}else {
			System.out.println("Number is zero");
		}

	}

}
