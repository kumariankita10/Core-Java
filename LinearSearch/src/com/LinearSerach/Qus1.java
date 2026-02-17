package com.LinearSerach;

public class Qus1 {

	public static void main(String[] args) {
	int[] arr= {2,3,4,5,3};
	int target=3;
	int res=linearSearch(arr,target);
	System.out.println(res);

	}
	 static int linearSearch(int arr[],int target) {
		 int start=0;
		 int end=arr.length-1;
		for(int i=0;i<=arr.length-1;i++) {
			if(arr[i]==target) {
				return i;
			}
		}
		return -1;
	 }

}
