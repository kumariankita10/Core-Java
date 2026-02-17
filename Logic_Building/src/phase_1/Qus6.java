package phase_1;

import java.util.Scanner;

//6. Take two numbers and print the larger one
public class Qus6 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter First Number:");
		 int a=sc.nextInt();
		 System.out.print("Enter Second Number:");
		 int b=sc.nextInt();
		 if(a>b) {
			 System.out.println(a+" "+"is the larger one");
		 }else {
			 System.out.println(b+" "+"is larger");
		 }
		 

	}

}