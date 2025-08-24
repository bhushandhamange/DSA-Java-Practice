package wba0.session10;

import java.util.Arrays;
import java.util.Scanner;

public class SecondLargest {

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int arr[] = new int[n];
		for (int i = 0; i < n; i++)
			arr[i] = sc.nextInt();
		int res = secondLargest(n, arr);
		System.out.println(res);
	}

	static int secondLargest(int n, int arr[]) {

		int max_2 = -1;
		Arrays.sort(arr);

		int max = arr[n - 1];
		for (int i = n - 2; i >= 0; i--) {
			if (arr[i] < max)
				return arr[i];
		}
		return max_2;
	}
}

/*
Problem Description
Given an array of n integers. Find the second maximum element in the given array. If the 2nd largest element doesn't exist then return -1.

Input format
First line contains integer n.

Next line contains n space separated integers.

Output format
Return the second maximum element in the array.

Sample Input 1
6

12 35 1 10 34 1

Sample Output 1
34

Explanation
The largest element of the array is 35 and the second largest element is 34.

Sample Input 2
3

10 5 10

Sample Output 2
5

Explanation
The largest element of the array is 10 and the second largest element is 5.

Constraints
2 <= n <= 10^4

1 <= element of array <= 10^5
*/