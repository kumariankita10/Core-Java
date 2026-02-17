package com.LinearSerach;

public class Demo {

	public static void main(String[] args) {
		int[] arr= {10,20,30,40,50,60,70};
		int target=40;
		int start=0;
		int end=arr.length-1;
	    for(int i=1;i<=arr.length-1;i++) {
		   if(arr[i]==target) {
			   System.out.println(i);
		   }
	   }
	  

	}

}
