package com.binarySerach;

import java.util.Scanner;

public class ComparisonBS {

	public static void main(String[] args) {
		int arr[] = { 2, 4, 6, 8, 9, 10 };
		Scanner sc = new Scanner(System.in);
		System.out.print("Target Elemnt is:");
		int key = sc.nextInt();
		int count =0;

		int start = 0;
		int end = arr.length - 1;

		while (start <= end) {
			count++;
			
			int mid = (start + end) / 2;
			if (arr[mid] > key) {
				end = mid - 1;

			} else if (arr[mid] < key) {
				start = mid + 1;
			} else {
				System.out.println(mid);
				
				//System.out.println(count);
				break;
			}
		}
      System.out.println(count);
      sc.close();
	}


	}


