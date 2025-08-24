package intv1.session2;

import java.util.Scanner;

public class FibonacciSeries {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();

		printFibSeries(n);
	}

	public static void printFibSeries(int n) {
		int a = 0;
		int b = 1;
		int c = 0;
		int count = 2;

		if (n == 1) {
			System.out.println(a);
		} else {
			System.out.println(a);
			System.out.println(b);
		}

		for (int i = 3; i <= n; i++) {
			c = a + b;
			a = b;
			b = c;
			System.out.println(c);
		}
	}
}

/*
 * Problem Description Write a program that takes a positive integer n as input
 * and prints the first n elements of the Fibonacci series.
 * 
 * First two elements in the fibonacci series are 0 and 1.
 * 
 * Input format A single positive integer n.
 * 
 * Output format The first n elements of the Fibonacci series line by line.
 * 
 * Sample Input 1 5
 * 
 * Sample Output 1 0
 * 
 * 1
 * 
 * 1
 * 
 * 2
 * 
 * 3
 * 
 * Explanation 0,1,1,2 and 3 are first 5 digits of fibonacci sequence.
 * 
 * Sample Input 2 8
 * 
 * Sample Output 2 0
 * 
 * 1
 * 
 * 1
 * 
 * 2
 * 
 * 3
 * 
 * 5
 * 
 * 8
 * 
 * 13
 * 
 * Explanation 0,1,1,2 and 3 are first 5 digits of fibonacci sequence.
 * 
 * Constraints 1 <= n <= 20
 */