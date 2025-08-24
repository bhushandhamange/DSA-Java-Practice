package dsa1.session9;

import java.util.Scanner;

public class GcdOfArray {

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		int arr[] = new int[n];
		for (int i = 0; i < n; i++)
			arr[i] = sc.nextInt();

		int res = gcdOfArray(n, arr);
		System.out.println(res);
	}

	static int gcdBasic(int a, int b) {
		if (b == 0)
			return a;
		return gcdBasic(b, a % b);
	}

	static int gcdOfArray(int n, int arr[]) {
		int ans = arr[0];

		for (int i = 1; i < n; i++) {
			ans = gcdBasic(ans, arr[i]);
		}
		return ans;
	}
}

/*
 * Problem Description Given an array of numbers, find GCD of the array
 * elements.
 * 
 * The greatest common divisor of two numbers is the largest positive integer
 * that evenly divides both numbers.
 * 
 * Input format First line contains n, the number of integers. Second line
 * contains n space separated integers.
 * 
 * Output format Return the gcd of array.
 * 
 * Sample Input 1 4
 * 
 * 4 6 8 16
 * 
 * Sample Output 1 2
 * 
 * Explanation gcd(4,6,8,16) = 2, as 2 is the greatest number that divides all
 * four numbers
 * 
 * Constraints 2 <= n <= 10^3
 * 
 * 1 <= nums[i] <= 10^3
 */
