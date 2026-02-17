package basics;

import java.util.Scanner;

/*Q-3) Write a java program to read person age and person salary and print his eligibility for 
marriage
Condition: If person age less than 30 and salary greater than 1 lakh then eligible for 
marriage  */

public class Test6 {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter Age:");
	int age=sc.nextInt();
	System.out.print("Enter Salary:");
	int sal=sc.nextInt(); 
	 if((age<30  &&  age>18)&&sal>=100000) {
		 System.out.println("Eligible for marriage");
	 }
	 else {
		 System.out.println("Not Eligible for marriage");
			
	 }
	sc.close();
}

}
