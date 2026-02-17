package basics;
import java.util.Scanner;
/*Q-2) Write a java program to read person basic salary and calculate Provident Fund 
amount from the basic salary
Formula: Provident Fund is 12 % of Basic Salary */

public class Test5 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Basic Salary");
		double basicSal=sc.nextDouble();
		
		double provfund= basicSal*0.12;
		
		
		System.out.println("Provident Fund from basic salary"+" "+basicSal+" "+"is"+" "+provfund);
		 sc.close();

	}

}
