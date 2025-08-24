package dsa2.session6;

import java.util.*;

class MinDiff {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int res = minDiff(n, a);

        System.out.println(res);

    }

    static int minDiff(int n, int a[]) {
    	// Sort the array to bring close elements together
        Arrays.sort(a);

        // Initialize the minimum difference to a large value
        int minDiff = Integer.MAX_VALUE;

        // Compare consecutive elements in the sorted array
        for (int i = 1; i < n; i++) {
            minDiff = Math.min(minDiff, a[i] - a[i - 1]);
        }

        return minDiff;
    }
}

/*
 * Problem Description
Find the minimum difference possible between any two elements in the given array.

Input format
There are 2 lines of input.

First line will contain a single integer n representing the size of the array.

Second line will contain n space separated integers representing the array.

Output format
Output the answer in single line.

Sample Input 1
3

1 2 4

Sample Output 1
1

Explanation 1
2 - 1 = 1 minimum difference

Constraints
2<=n<=100000

1<=A[i]<=1000000000
 */
