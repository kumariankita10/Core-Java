package com.binarySerach;

public class Recursion_BS {

	public static void main(String[] args) {
		int[] arr= {3,4,5,6,7,8,9};
		int start=0;
		int end=arr.length-1;
		int key=7;
		System.out.print(BS(arr,key,start,end));
		

	}
	static int BS(int[] arr,int key,int start,int end) {
		int mid=(start+end)/2;
		if(start>end) {
			return -1;
		}
		if(key >arr[mid]) {
			return BS(arr,key,mid+1,end);
		}
		else if(key<arr[mid]) {
			return BS(arr,key,start,mid-1);
		
			
		}else {
			return mid;
		}
		
		
	}

}
