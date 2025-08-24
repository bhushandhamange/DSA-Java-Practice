package dsa2.session3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class MergeIntervals {

	public int[][] mergeIntervals(int[][] intervals) {
		// Sort intervals based on the start time (first element of each interval)
		Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

		List<int[]> mergedIntervals = new ArrayList<>();
		int[] currentInterval = intervals[0];

		for (int i = 1; i < intervals.length; i++) {
			int[] interval = intervals[i];
			if (interval[0] <= currentInterval[1]) {
				// Overlapping intervals, merge them
				currentInterval[1] = Math.max(currentInterval[1], interval[1]);
			} else {
				// No overlap, add currentInterval to result and update currentInterval
				mergedIntervals.add(currentInterval);
				currentInterval = interval;
			}
		}

		// Add the last interval to the result
		mergedIntervals.add(currentInterval);

		// Convert List<int[]> to int[][]
		return mergedIntervals.toArray(new int[mergedIntervals.size()][]);
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		int n = scanner.nextInt();

		int[][] nums = new int[n][2];

		for (int i = 0; i < n; i++) {
			nums[i][0] = scanner.nextInt();
			nums[i][1] = scanner.nextInt();
		}

		int[][] results = new MergeIntervals().mergeIntervals(nums);

		for (int i = 0; i < results.length; ++i) {
			System.out.printf("%d %d\n", results[i][0], results[i][1]);
		}
	}
}

/*
 * Problem Description An interval is a range, with a starting value and ending
 * value. [1, 3] indicates elements 1, 2, 3 and so on.
 * 
 * Given a collection of intervals, merge all overlapping intervals. The result
 * should only have mutually exclusive intervals - meaning that no number should
 * be common between two intervals, in the result.
 * 
 * Note: The merged intervals should be printed in increasing order of start
 * value.
 * 
 * Input format There are N+1 lines of input.
 * 
 * First line contains N, the number of intervals
 * 
 * Next N lines contain 2 space separated integers A and B, which represent the
 * start and end of an interval
 * 
 * Output format For the X merged intervals, print each interval (the start and
 * end being space separated) on a separate line
 * 
 * Constraints 1 <= N <= 50000
 * 
 * 0 <= A, B <= 1e9
 * 
 * B >= A
 * 
 * Sample Input 1 4
 * 
 * 1 3
 * 
 * 2 6
 * 
 * 8 10
 * 
 * 15 18
 * 
 * Sample Output 1 1 6
 * 
 * 8 10
 * 
 * 15 18
 * 
 * Explanation 1 Since intervals [1 3] and [2 6] overlap, merge them into [1 6]
 * 
 * Sample Input 2 2
 * 
 * 1 4
 * 
 * 4 5
 * 
 * Sample Output 2 1 5
 * 
 * Explanation 2 Intervals [1 4] and [4 5] overlap and get merged into [1 5]
 */
