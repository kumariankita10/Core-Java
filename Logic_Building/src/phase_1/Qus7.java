package phase_1;

import java.util.Scanner;

public class Qus7 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter First Number:");
		 int a=sc.nextInt();
		 System.out.print("Enter Second Number:");
		 int b=sc.nextInt();
		 System.out.print("Enter Third Number:");
		 int c=sc.nextInt();
		 
		 if(a>=b && a>=c) {
			 System.out.println(a+" "+"is the larger one");
		 }else if(b>=a && b>=c)  {
			 System.out.println(b+" "+"is larger");
		 }else {
			 System.out.println(c+" "+"is larger");
		 }

	}

}
