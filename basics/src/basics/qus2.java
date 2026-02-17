package basics;
import java.util.*;


public class qus2 {
	public static int PrintNum(int n) {
		if(n==1) {
			return 1;
		}
		return (n-1);
		
	}
	
    public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);
		 int n=sc.nextInt();
		
			 System.out.println(PrintNum(n));
 }
}
