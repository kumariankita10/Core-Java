package basics;
import java.util.Scanner;
/*Q-5) Write a java program to print mathematical table of given number */

public class Test8 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		int n=sc.nextInt();
		for(int i=1;i<=10;i++) {
			int multiplication=n*i;
			System.out.println(n+"*"+i+"="+multiplication);
		}
		sc.close();
 }

}
