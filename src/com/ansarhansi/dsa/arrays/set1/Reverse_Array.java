package com.ansarhansi.dsa.arrays.set1;

import java.util.Arrays;

public class Reverse_Array {

	// Approach 1: Using an backward loop
	public static void approach1(int[] arr) {
		for (int i = arr.length - 1; i >= 0; i--) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
	}

	// Approach 2: Using a Temporary Variable
	public static void approach2(int[] arr) {
		int i = 0, j = arr.length - 1;
		while (i < j) {
			int t = arr[i];
			arr[i] = arr[j];
			arr[j] = t;
			i++;
			j--;

		}
		System.out.println(Arrays.toString(arr));
	}

	// Approach 3: Using Extra Array 
	public static void approach3(int[] arr) {
		int b[] = new int[arr.length];
		for (int i = 0; i < arr.length; i++)
			b[i] = arr[arr.length - 1 - i];

		System.out.println(Arrays.toString(b));
	}

	// Approach 4: Using Recursion
	public static void reverse(int[] arr, int i, int j) {

		if (i >= j) {
			return;
		}
		int t = arr[i];
		arr[i] = arr[j];
		arr[j] = t;
		reverse(arr, i + 1, j - 1);
	}

	public static void main(String[] args) {

		int[] arr1 = { 10, 20, 30, 40, 50 };
		int[] arr2 = { 10, 20, 30, 40, 50 };
		int[] arr3 = { 10, 20, 30, 40, 50 };
		int[] arr4 = { 10, 20, 30, 40, 50 };

		System.out.print("Approach 1: ");
		approach1(arr1);

		System.out.print("Approach 2: ");
		approach2(arr2);

		System.out.print("Approach 3: ");
		approach3(arr3);

		System.out.print("Approach 4: ");
		reverse(arr4, 0, arr4.length - 1);
		System.out.println(Arrays.toString(arr4));

	}
}