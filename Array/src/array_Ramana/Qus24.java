package array_Ramana;

import java.util.Arrays;

//Write a Java Program to Convert 0 to -1 and -1 to 0
//Input-{0,2,-1,0,2,-1,3}  Output-{-1,2,0,-1,2,0,3}
public class Qus24 {

	public static void main(String[] args) {
		int[] arr={0,2,-1,0,2,-1,3};
	
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==0 ) {
			 arr[i]=-1;
			}
			else if(arr[i]==-1) {
				arr[i]=0;
			}
			
		}
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		 
	}	
	
}
		


