package array_Ramana;

import java.util.Arrays;

//25. Input-(23,55,57,93,10,1}

//Output-{5,1,3,3,1,1} (Sum of each element up to single digit)

public class Qus25 {

	public static void main(String[] args) {
		int[] arr={23,55,57,93,10,1};
		int[] a=new int[arr.length];
	
	
		for(int i=0;i<arr.length;i++) {
			int n=arr[i];
			
//			while(n>9) {
//				int sum=0;
//			
			while(n>0) {
				int sum=0;
		        sum=sum+n%10;
		        n=n/10; 
			    n=sum;
	}	
			  a[i]=n;
}
		System.out.println(Arrays.toString(a));

	}

}
