package array_Ramana;

import java.util.HashSet;

//27. Write a Java program to remove duplicates.//Input-{1,2,1,3,2,4)  Output-{1,2,3,4}
public class Qus27 {

	public static void main(String[] args) {
		int[]arr= {1,2,1,3,2,4};
		 HashSet<Integer> set=new HashSet();
		 for(int i=0;i<arr.length;i++) {
			 set.add(arr[i]);
		 }
		   System.out.println(set);
	}

}
