package basics;
import java.util.Scanner;
/*Q-8) Write a java program to find sum of digits of given number*/
public class Test10SumOFdigit {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number:");
		int n=sc.nextInt();
		int sum=0;
		 while(n>0) {
		 int digit=n%10;
		 n=n/10;
		 sum=sum+digit;
		
		 }
		 System.out.println(sum);
		 sc.close();

	}

}
