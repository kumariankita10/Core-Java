package array_Ramana;

public class Qus20 {
//Find the Largest element in the given array
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 7, 4, 5, 6 };
		int largest_element = arr[0];
		for (int i = 0; i < arr.length; i++) {
			   
				if (arr[i] > largest_element) {
					largest_element = arr[i];
				}
			}
		System.out.println("The Largest element in the given array:" + largest_element);
	}
}