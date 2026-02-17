package com.binarySerach;

public class SortedNotSoretdArrayBinarySrch {
	public static void main(String[] args) {
		int [] arr= {90,80,70,60,50,40,20,10};
		int target=60;
		int ans=orderAgnosticsBS(arr,target);
		System.out.println(ans);
	}
	 static int orderAgnosticsBS(int [] arr,int target) {
		 int start=0;
		 int end=arr.length-1;
		  boolean isAsc = false;
		  if(arr[start]<arr[end] )
			  isAsc=true;
		  
		   while(start<=end) {
			   int mid=(start+end)/2;
			   if(arr[mid]==target) {
				   return mid;
			   }
			   if(isAsc) {
				   if(target<arr[mid]) {
					  end=mid-1; 
				   }else {
					   start=mid+1;
				   }
				   
			   }else {
				  if(target>arr[mid]) {
					  end=mid-1;
				  }else {
					  start=start+1;
				  }
			   }
		   }
		   return -1;
		  
		  }
	     
	 

}
