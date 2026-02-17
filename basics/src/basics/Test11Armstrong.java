package basics;
import java.util.Scanner;

/*Q-9) Write a java program to check given number is Armstrong number or not*/
public class Test11Armstrong {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 System.out.print("Enter Number:");
		 int n=sc.nextInt();
		 int sum=0;
		 int temp=n;
		 int count=0;
		//For counting the digits   
		 int temp1=n;
		 while(temp1>0) {
			 count++;
			 temp1=temp1/10;
		 }
		 
		  while(n>0) {
			 int d=n%10;
			 
			 sum=sum+(int)Math.pow(d,count);
			 n=n/10;
		 }
		// int temp=n;
		 if(sum==temp) {
			 System.out.println("Armstrong");
			 
		 }else {
			 System.out.println(" Not Armstrong");
		 }
		 
		 
		 
		 
		 sc.close();
		 
	}

}
