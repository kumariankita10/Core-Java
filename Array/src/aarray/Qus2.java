package aarray;

public class Qus2 {

	public static void main(String[] args) {
		 int[] arr= {10,20,30,40,50,60};
		  System.out.println("Array Elements Are:");
		 for(int i=0;i<arr.length;i++) {
			 System.out.print(arr[i]+" ");
		}
		 System.out.println();
		 System.out.println("--------");
		 System.out.println("Element at 4th Index is:"+arr[3]);
		 System.out.println("Size of the Given Array is:"+arr.length);
		 System.out.println("In reverse Order");
		 for(int i=arr.length-1;i>=0;i--) {
			 System.out.println(arr[i]);
		 }
		 
	}

}
