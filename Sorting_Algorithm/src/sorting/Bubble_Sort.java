package sorting;

import java.util.Arrays;

public class Bubble_Sort {

	public static void main(String[] args) {
		int arr[]= {12,5,9,27,1,2};
		System.out.print("Before Sorting:-->");
		 System.out.println(Arrays.toString(arr));
		 sort(arr);
		 System.out.print("After Sorting:-->");
		 System.out.println(Arrays.toString(arr));
		
	} 
		  static void sort(int[]arr) {
		 for(int i=0;i<arr.length;i++) {
			 for(int j=0;j<arr.length-1-i;j++) {
				 if(arr[j]>arr[j+1]) {
					 int temp=arr[j];
					 arr[j]=arr[j+1];
					 arr[j+1]=temp;
				}
			 }
			 
		 }
		
		

	}

}
