package sorting;

import java.util.Arrays;

public class Selection_Sort {

	public static void main(String[] args) {
		int[] arr = { 13, 46, 7, 8, 5, 1 };
		System.out.println("Before Sorting:");
		System.out.println(Arrays.toString(arr));
		System.out.println("After Sorting:");
		int[] sort = sort(arr);
		System.out.println(Arrays.toString(sort));

	}

	static int[] sort(int[] arr) {
		for (int i = 0; i <= arr.length - 1; i++) {
			int min = i;

			for (int j = i; j <= arr.length - 1; j++) {
				if (arr[min] > arr[j]) {
					min = j;
				}
			}
			int temp = arr[min];
			arr[min] = arr[i];
			arr[i] = temp;

		}
		return arr;
	}

}
