package array_Ramana;



//15. Write a Java program to print an array's last index value of a given element.

//Input-(1,2,9,3,9,4,9,6,7,8) find the last index of 9

//Output-(5)

public class Qus15 {

	public static void main(String[] args) {
		int[] arr= {1,2,9,3,9,4,9,6,7,8};
		int key=9;
		int last_index=-1;

		for(int i=0;i<arr.length;i++) {
			if(arr[i]==key) {
				last_index=i;
			}
			
		}
		if(last_index!=-1) {
		  System.out.println("The last index of the value of a given element 9 is:"+last_index);
		} else {
			System.out.println();
		}
		
		
		
		
		
		
		
		

	}

}
