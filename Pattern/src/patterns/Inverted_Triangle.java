package patterns;
import java.util.*;

public class Inverted_Triangle {
	 public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 System.out.print("Input=");
		 int n=sc.nextInt();
		 
		 for(int i=1;i<=n;i++) {
			 
			 for(int j=i;j<=n;j++) {
				 System.out.print("*");
			 }
			 System.out.println();
		 }
		
		 
		 
	 }

}
