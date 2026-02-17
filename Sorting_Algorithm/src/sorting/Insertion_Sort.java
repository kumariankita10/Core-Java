package sorting;

import java.util.Arrays;

public class Insertion_Sort {

	public static void main(String[] args) {
		 int[] arr= {12, 5, 9, 27, 1, 2};
		 System.out.print("Before sorting:-->");
		 System.out.println(Arrays.toString(arr));
		 System.out.println("After Sorting-->");
		 sort(arr);
		 System.out.println(Arrays.toString(arr));

	}
	 public static void sort(int[]arr) {
		 for(int i=0;i<arr.length;i++) {
			 int j=i;
			 while(j>0 && arr[j-1]>arr[j]) {
				 int temp=arr[j];
				 arr[j]=arr[j-1];
				 arr[j-1]=temp;
				 j--;
			 }
		 }
	 }

}
