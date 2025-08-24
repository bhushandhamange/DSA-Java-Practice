package dsa2.session4;

import java.io.*;
import java.util.Scanner;
public class  ContigiousSequence {
	public static  long contigiousSequence(int arr[] , int n) {
		long sum = 0;
		long max = Integer.MIN_VALUE;

		for (int i = 0 ; i < n ; i++) {
			sum = sum + arr[i];

			if (arr[i] > sum) {
				sum = arr[i];
			}

			max = Math.max(sum, max);
		}
		return max;
	}
	
	public static void  main (String args []) {

		Scanner sc =  new  Scanner (System.in);

		int n = sc.nextInt();
		int arr [] = new int[n];
		for ( int i = 0 ; i < n; i++)
			arr[i] = sc.nextInt();

		long max = contigiousSequence(arr, n);
		System.out.println(max);

	}
}

/*
 * Problem Description
Given an array, find a non-empty contiguous subarray with the largest sum.

Input format
There are 2 lines of input.

First line contains N, the number of elements in the array.

Second line contains N space separated numbers, representing the array elements.

Output format
A single integer which is the maximum possible contiguous subarray sum

Constraints
1 ≤ N ≤ 10^5

-10^9 ≤ A[i] ≤ 10^9

Sample Input 1
8

-2 -3 4 -1 -2 1 5 -3

Sample Output 1
7

Explanation 1
The subarray [4 -1 -2 1 5] has sum 7, which is the maximum possible.
 */
