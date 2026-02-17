package phase_1;

import java.util.Scanner;

// 2. Check if a number is even or odd.
public class Qus2 {

	public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter Number:");
     int n=sc.nextInt();
     if(n%2==0) {
    	 System.out.println("The Given Number is Even !!");
     }else {
    	 System.out.println("The Given Number is Odd !!");
     }

	}

}
