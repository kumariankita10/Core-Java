package array_Ramana;

/*2. Write a Java program to print even index values of an array.

Input-(1,2,3,4,5,6)

Output-(1.3.5.) */
public class Qus2 {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5 };
		for (int i = 0; i < arr.length; i++) {
			if (i%2==0) {
				System.out.print(arr[i]+" ");

			}
		}

	}

}
