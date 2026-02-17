package loops;
import java.util.*;
public class Q2_SumInRange {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the Number:");
		int n=sc.nextInt();
		int sum=0;
		for(int i=1;i<=n;i++) {
			if(i<=n) {
				sum=sum+i;
			}
		}
		System.out.print("The sum of 1st" +" "+n+" "+"Natural number is:"+sum);
        sc.close();
	}

}
