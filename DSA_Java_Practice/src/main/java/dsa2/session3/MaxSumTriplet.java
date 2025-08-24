package dsa2.session3;

import java.util.Scanner;

public class MaxSumTriplet {

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while (t-- > 0) {

			int n = sc.nextInt();
			long arr[] = new long[n];

			for (int i = 0; i < n; i++)
				arr[i] = sc.nextLong();

			long result = maxSumTriplet(n, arr);

			System.out.println(result);

		}

	}

	static long maxSumTriplet(int n, long arr[]) {

		if (n < 3) {
			return 0; // Not enough elements to form a triplet
		}

		// Initialize variables to track the maximum triplet sum
		long maxSum = 0;

		// Traverse the array to find the maximum sum of a valid triplet
		for (int j = 1; j < n - 1; j++) {
			long leftMax = Long.MIN_VALUE;
			long rightMax = Long.MIN_VALUE;

			// Find the maximum element on the left of arr[j] such that arr[i] < arr[j]
			for (int i = 0; i < j; i++) {
				if (arr[i] < arr[j]) {
					leftMax = Math.max(leftMax, arr[i]);
				}
			}

			if (leftMax == Long.MIN_VALUE) {
				continue; // No valid left element for arr[j]
			}

			// Find the maximum element on the right of arr[j] such that arr[k] > arr[j]
			for (int k = j + 1; k < n; k++) {
				if (arr[k] > arr[j]) {
					rightMax = Math.max(rightMax, arr[k]);
				}
			}

			if (rightMax == Long.MIN_VALUE) {
				continue; // No valid right element for arr[j]
			}

			// Calculate triplet sum and update maxSum if needed
			long tripletSum = leftMax + arr[j] + rightMax;
			maxSum = Math.max(maxSum, tripletSum);
		}

		return maxSum;
	}
}

/*
 * Problem Description Given an array nums, you need to find the maximum sum of
 * triplet (nums[i] + nums[j] + nums[k]) such that 0 <= i < j < k and nums[i] <
 * nums[j] < nums[k]. If no such triplet exists print 0.
 * 
 * Input format There are 2t+1 lines of input
 * 
 * First line contains an integer t - No of test cases.
 * 
 * First line of each test case contains an integer n - No of elements in the
 * array.
 * 
 * Second line of each test case contains N space separated integers - The array
 * nums.
 * 
 * Output format For each test case print the answer in a new line.
 * 
 * Sample Input 1 3
 * 
 * 7
 * 
 * 3 7 4 2 5 7 5
 * 
 * 4
 * 
 * 5 2 4 5
 * 
 * 3
 * 
 * 3 2 1
 * 
 * Sample Output 1 16
 * 
 * 11
 * 
 * 0
 * 
 * Explanation 1 In the first case valid triplets are: [3,4,5], [3,4,7],
 * [4,5,7], [2,5,7]. Out of these [4,5,7] has the maximum sum, 16.
 * 
 * In the second case, it’s [2, 4, 5] with sum 11.
 * 
 * In the third case there are no valid triplets.
 * 
 * Constraints 1 <= t <= 100
 * 
 * 3 <= n <= 300
 * 
 * 1 <= nums[i] <= 10^9
 * 
 * It is guaranteed that the sum of n over all test cases is less than 3000.
 */
