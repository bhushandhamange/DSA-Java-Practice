package wba2.session1;

import java.util.ArrayList;
import java.util.Scanner;

public class RotateArray {

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int k = sc.nextInt();

		ArrayList<Integer> numbers = new ArrayList<>();

		for (int i = 0; i < n; i++) {
			numbers.add(sc.nextInt());
		}
		ArrayList<Integer> ans = rotateArray(numbers, k);
		for (Integer x : ans) {
			System.out.print(x + " ");
		}
	}

	static ArrayList<Integer> rotateArray(ArrayList<Integer> numbers, int k) {
		k = k % numbers.size();
		int n = numbers.size();
		ArrayList<Integer> newNumbers = new ArrayList<>();

		for (int i = n - k; i < n; i++) {
			newNumbers.add(numbers.get(i));
		}

		for (int i = 0; i < n - k; i++) {
			newNumbers.add(numbers.get(i));
		}
		return newNumbers;
	}
}

/*
 * Problem Description Given an array, rotate the array to the right by k steps,
 * where k is non-negative.
 * 
 * Input format First line contains two space separated integers N and K. Second
 * line contains n space separated integers.
 * 
 * Output format Only line contains N space separated integers.
 * 
 * Sample Input 1 7 3
 * 
 * 1 2 3 4 5 6 7
 * 
 * Sample Output 1 5 6 7 1 2 3 4
 * 
 * Explanation rotate 1 steps to the right: [7,1,2,3,4,5,6] rotate 2 steps to
 * the right: [6,7,1,2,3,4,5] rotate 3 steps to the right: [5,6,7,1,2,3,4]
 * 
 * Constraints 1 <= N,K <= 100000 -10^9 <= A[i] <= 10^9
 */
