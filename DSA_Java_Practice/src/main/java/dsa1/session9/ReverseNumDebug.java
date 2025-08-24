package dsa1.session9;

import java.util.Scanner;

public class ReverseNumDebug {

	// NOTE: Please do not modify this function
	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);
		long num = sc.nextLong();
		long reverse = reverseNum(num);
		System.out.println(reverse);
	}

	// TODO: Implement this method
	static long reverseNum(long num) {
		long reverse = 0;
		while (num > 0) {
			long d = num % 10;
			reverse = reverse * 10 + d;
			num = num / 10;
		}
		return reverse;
	}
}

/*
 * Problem Description Given a number, return the reverse of that number.
 * 
 * Input format A single integer N.
 * 
 * Output format Reverse the number and return the number. Note number must
 * start with (1-9) digits only unless it is a single digit number.
 * 
 * Sample Input 1 15
 * 
 * Sample Output 1 51
 * 
 * Explanation 15 when reversed would be converted to 51
 * 
 * Sample Input 2 7
 * 
 * Sample Output 2 7
 * 
 * Explanation 7 when reversed would be converted to 7
 * 
 * Constraints 0 <= N <= 10^12
 */