package phase_1;

import java.util.Scanner;

//4.Check if a number is divisible by both 3 and 5
public class Qus4 {

	public static void main(String[] args) {
		System.out.println("Enter Number");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		  if((n%3==0 ) && (n%5==0)) {
			  System.out.println("Number is divisible by both 3 and 5");
		  }else {
			  System.out.println("Number is not divisible by both 3 and 5");
		  }
		
		

	}

}
