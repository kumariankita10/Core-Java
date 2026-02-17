package basics;
import java.util.*;
public class ArmstrongNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		
		int temp=n;
		int count=0;
		int sum=0;
		//count digit
		while(temp>0) {
			temp=temp/10;
		    count++;
		}
		 temp=n;
		   while(n>0) 
		   {
	        int d=n%10;
	        sum=sum+(int)Math.pow(d,count);
	        n=n/10;
		}
		   if(sum==temp) {
					System.out.println("Armstrong number");
			}else {
				System.out.println("Not a Armstrong number");
			}
		}
}
	
