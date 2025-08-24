package dsa1.session9;

import java.util.Scanner;

public class DecimalToBinary {

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int res = decimalToBinary(n);
		System.out.println(res);
	}

	static int decimalToBinary(int n) {
		int binary = 0;
		int place = 1;

		while (n > 0) {
			int rem = n % 2;
			binary = binary + rem * place;
			place = place * 10;
			n = n / 2;
		}
		return binary;
	}
}

/*
 * Problem Description Given a decimal number n, compute its binary equivalent.
 * 
 * Input format First line contains an integer - n
 * 
 * Output format Return the binary equivalent of decimal number
 * 
 * Sample Input 1 7
 * 
 * Sample Output 1 111
 * 
 * Explanation 111 -> 2^0 + 2^1 + 2^2
 * 
 * 1 + 2 + 4 = 7
 * 
 * Constraints 1 <= n <= 1000
 */