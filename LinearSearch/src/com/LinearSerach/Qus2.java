package com.LinearSerach;

public class Qus2 {

	public static void main(String[] args) {

		int[] arr = {2,-4,4,0,10};
		int target =6;
		int res = linearSearch(arr, target);
		System.out.println(res);

	}

	static int linearSearch(int arr[], int target) {
		int start = 0;
		int end = arr.length - 1;
		for (int i = 0; i <= arr.length - 1; i++) {
			if (arr[i] == target) {
				return i;
			}
		}
		return -1;
	}

}
