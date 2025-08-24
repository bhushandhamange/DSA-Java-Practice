package dsa1.session9;

import java.util.Scanner;

public class NthFibonacciNumberDebug {
	// NOTE: Please do not modify this function
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int ans = nthFibonacciNumber(n);
		System.out.println(ans);
	}

	public static int fib_count = 0;

	public static int nthFibonacciNumber(int n) {

		if (n == 0)
			return 0;
		if (n == 1)
			return 1;

		int n1 = 1, fib = 0;
		int n2 = 1;
		fib_count = 1;
		while (fib < n) {
			fib = n1 + n2;
			n1 = n2;
			n2 = fib;
			fib_count = fib_count + 1;
		}

		return fib_count;
	}
}

/*
 * Problem Description Given a number n, you have to find the number of
 * Fibonacci numbers lesser than n.
 * 
 * Input format First line contains an integer n - the given number.
 * 
 * Output format Print the number of Fibonacci numbers lesser than n.
 * 
 * Sample Input 1 3
 * 
 * Sample Output 1 3
 * 
 * Explanation Standard Fibonacci sequence is 1,1,2,3,5....
 * 
 * So number of Fibonacci numbers less than 3 are 3 (1,1,2)
 * 
 * Constraints n >= 0
 */
