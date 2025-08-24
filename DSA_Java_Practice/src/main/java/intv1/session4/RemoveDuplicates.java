package intv1.session4;

import java.util.HashSet;
import java.util.Scanner;

public class RemoveDuplicates {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int[] arr = new int[n];

		for (int i = 0; i < n; i++) {
			arr[i] = scan.nextInt();
		}

		removeDuplicate(arr);
	}

	public static void removeDuplicate(int[] arr) {
		HashSet<Integer> set = new HashSet<>();
		for (int i : arr) {
			set.add(i);
		}

		for (Integer i : set.toArray(new Integer[0])) {
			System.out.print(i + " ");
		}
	}
}

/*
 * Problem Description Remove duplicate elements from an array without using
 * built-in methods and print the resultant array. The output can be in any
 * order.
 * 
 * Input format First line contains an integer 'n', the size of the array.
 * 
 * Second line contains 'n' integers, the elements of the array.
 * 
 * Output format Print all unique elements in the array in any order.
 * 
 * Sample Input 1 5
 * 
 * 1 1 2 42 3
 * 
 * Sample Output 1 1 2 42 3
 * 
 * Explanation Here, since the number 1 appears twice, we remove one instance of
 * 1. All other elements are unique, so we print them in the output as they are.
 * 
 * Constraints 1 <= n <= 1000
 * 
 * 1 <= arr[i] <= 100
 */
