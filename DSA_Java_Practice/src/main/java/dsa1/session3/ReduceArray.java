package dsa1.session3;

import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Scanner;

public class ReduceArray {

	// NOTE: Please do not modify this function
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();

		int a[] = new int[n];

		for (int i = 0; i < n; i++) {
			a[i] = Integer.parseInt(sc.next());
		}

		int ans = reduceArray(n, a);
		System.out.println(ans);
	}

	// TODO: Implement this method
	static int reduceArray(int n, int a[]) {
		int diff = 0;
		int max1, max2;
		PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

		for (int j = 0; j < n; j++) {
			pq.add(a[j]);
		}

		while (pq.size() > 1) {
			max1 = pq.remove();
			max2 = pq.remove();
			pq.add(max1 - max2);
		}

		if (pq.size() == 1)
			return pq.peek();
		else
			return 0;
	}
}

/*
 * Problem Description There is an array of N elements. Perform the following
 * operation until there are one or no elements left in the array :
 * 
 * Remove the largest and second largest element from the array and insert their
 * absolute difference back in the array.
 * 
 * Input format There are two lines of input.
 * 
 * First line contains N, the number of elements.
 * 
 * Second line contains N space separated integers.
 * 
 * Output format Print the last element left in the array.
 * 
 * Sample Input 1 5
 * 
 * 2 1 11 13 7
 * 
 * Sample Output 1 2
 * 
 * Constraints 1 <= N <= 10^5
 * 
 * 1 <= A[i] <= 10^9
 */