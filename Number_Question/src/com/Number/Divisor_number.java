package com.Number;
import java.util.Scanner;
//Print all divisor of a number
public class Divisor_number {

	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    System.out.println("Enter Number");
	    int n=sc.nextInt();
	    for(int i=1;i<=n;i++) {
	    	  if(n%i==0) {
	    		 System.out.print(i+" ");  
	    	  }
	    }
	}

}
