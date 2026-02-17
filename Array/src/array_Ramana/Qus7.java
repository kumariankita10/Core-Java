package array_Ramana;
/*Write a Java program to print even index values sum and odd index values sum.
Input-(1,2,3,4,5,6)
Output-9 (sum of even index), 12(sum of odd index)}*/

public class Qus7 {

	public static void main(String[] args) {
		int arr[] = { 1, 2, 3, 4, 5, 6 };
		int sum = 0;
		int sum1 = 0;
		for (int i = 0; i < arr.length; i++) {
			if (i % 2 == 0) {
				sum = sum + arr[i];

			} else {

				sum1 = sum1 + arr[i];
			}
		}
		System.out.println("sum of even index:" + sum);
		System.out.println("sum of odd index:" + sum1);

	}

}
