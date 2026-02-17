package array_Ramana;
/*3. Write a Java program to print odd index values of an array.

Input-(1,2,3,4,5,6)

Output-(2,4,6) */

public class Qus3 {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5, 6 };
		for (int i = 0; i < arr.length; i++) {
			if (i % 2 != 0) {
				System.out.print(arr[i]+" ");

			}
		}

	}

}
