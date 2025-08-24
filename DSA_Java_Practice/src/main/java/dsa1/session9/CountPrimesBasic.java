package dsa1.session9;

import java.io.IOException;
import java.util.Scanner;

public class CountPrimesBasic {

	// Implement your solution by completing the below function
	public int countPrimes(int n) {
		int count = 0;

		for (int i = 2; i < n; i++) {
			if (isPrime(i))
				count++;
		}
		return count;
	}

	private static boolean isPrime(int n) {
		if (n <= 1) {
			return false;
		}
		for (int i = 2; i <= Math.sqrt(n); i++) {
			if (n % i == 0) {
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args) throws IOException {
		Scanner scanner = new Scanner(System.in);
		int num = scanner.nextInt();
		scanner.close();
		int result = new CountPrimesBasic().countPrimes(num);
		System.out.print(Integer.toString(result));
	}
}

/*
 * Problem Description Count the number of prime numbers less than a
 * non-negative number, n.
 * 
 * Input format Single line containing one integer N
 * 
 * Output format Single line containing one number denoting the number of prime
 * numbers less than N
 * 
 * Sample Input 1 10
 * 
 * Sample Output 1 4
 * 
 * Explanation There are 4 prime numbers less than 10, they are 2, 3, 5, 7.
 * 
 * Constraints 1<=N=100000
 */