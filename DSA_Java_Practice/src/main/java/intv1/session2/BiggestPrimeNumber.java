package intv1.session2;

import java.util.Scanner;

public class BiggestPrimeNumber {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();

		printLargestPrimeNumber(n);
	}

	public static void printLargestPrimeNumber(int n) {
		int upperLimit = (int) Math.pow(10, n) - 1;
		int lowerLimit = (int) Math.pow(10, n - 1);

		for (int num = upperLimit; num >= lowerLimit; num--) {
			if (isPrime(num)) {
				System.out.println(num);
				return;
			}
		}
	}

	static boolean isPrime(int num) {
		if (num < 2) {
			return false;
		}
		for (int i = 2; i <= Math.sqrt(num); i++) {
			if (num % i == 0) {
				return false;
			}
		}
		return true;
	}
}

/*
 * Problem Description Write a program that takes a positive integer n as input
 * and prints the largest prime number with exactly n digits.
 * 
 * Input format A single positive integer n.
 * 
 * Output format The largest prime number with exactly n digits.
 * 
 * Sample Input 1 3
 * 
 * Sample Output 1 997
 * 
 * Explanation The largest prime number with 3 digits
 * 
 * Sample Input 2 4
 * 
 * Sample Output 2 9973
 * 
 * Explanation The largest prime number with 4 digits.
 * 
 * Constraints 1 <= n <= 9
 */
