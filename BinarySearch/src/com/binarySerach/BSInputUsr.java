package com.binarySerach;

import java.util.Scanner;

public class BSInputUsr {

	public static void main(String[] args) {
		int arr[] = { 2, 4, 6, 8, 10, 12 };
		Scanner sc = new Scanner(System.in);
		System.out.print("Target Elemnt is:");
		int key = sc.nextInt();

		int start = 0;
		int end = arr.length - 1;

		while (start <= end) {
			int mid = (start + end) / 2;
			if (arr[mid] > key) {
				end = mid - 1;

			} else if (arr[mid] < key) {
				start = mid + 1;
			} else {
				System.out.println(mid);
				break;
			}
		}

	}

}
