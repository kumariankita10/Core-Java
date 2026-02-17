package basics;
/*Q-10) Write a java program to print first 100 prime numbers*/
import java.util.Scanner;
public class Test12 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number:");
		int n=sc.nextInt();
		int count=0;
		for(int i=1;i<=100;i++) {
			
		if(n<2) {
			System.out.println(" Not Prime Number");
			return;
		}
		for(int j=2;j<=i/2;i++) {
			if(i%j==0) {
				System.out.println("Not Prime");
				return;
			}
		}
		}
		
		
		System.out.println("Prime");
		 sc.close();
	}

}
