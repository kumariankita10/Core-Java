package array_Ramana;
//10. Write a Java program to print the 2nd last element of an array.

//output:5  Input-(1,2,3,4,5,6)

public class Qus10 {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 6, 7, 6 };
		for (int i = 0; i < arr.length; i++) {
			if (i ==arr.length-2){
				System.out.print(arr[i]);
			}
		}

	}

}
