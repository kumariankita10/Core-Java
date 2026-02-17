package array_Ramana;
import java.util.*;

public class Qus14 {

	public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the size");
    int n=sc.nextInt();
      int[] arr=new int[n];
      System.out.print("The elements in the given array is:");
      
      for(int i=0;i<n;i++) {
    	  arr[i]=sc.nextInt();
      }
       
      System.out.println("The Even Number in the given array is:");
     for(int i=0;i<n;i++) {
    	 if(arr[i]%2==0) {
    		 System.out.print(arr[i]+" ");
    	 }
     }
     sc.close();
	}

}
