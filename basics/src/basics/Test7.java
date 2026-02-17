package basics;
import java.util.Scanner;
/*Q-4) Write a java program to find factorial of given number */

public class Test7 {

	public static void main(String[] args) {
	  Scanner sc=new Scanner(System.in);
	  System.out.println("Enter Number:");
	  int n=sc.nextInt();
	  int fact=1;
	  
	  for(int i=1;i<=n;i++) {
		 fact=fact*i;
	  }
	  System.out.println(fact);
	  
	  
	  
	  
	  sc.close();
	  

	}

}
