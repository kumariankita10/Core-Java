package basics;
import  java.util.Scanner;
/*Q-6) Write a java program to print numbers from 100 to 1 */

public class Test9 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number:");
		int n=sc.nextInt();
		for(int i=n;i>=1;i--) {
//			if(i==3) {
//				continue;
//			}
			System.out.println(i);
		}
		
		
		sc.close();
		
		
		

	}

}
