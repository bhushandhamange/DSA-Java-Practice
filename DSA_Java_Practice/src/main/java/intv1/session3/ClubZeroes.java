package intv1.session3;

import java.util.Arrays;
import java.util.Scanner;

public class ClubZeroes {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		String s = scan.next();

		reArrangeString(s);
	}

	public static void reArrangeString(String s) {
		char[] charArray = s.toCharArray();

		Arrays.sort(charArray);
		System.out.println(charArray);
	}
}

/*
 * Problem Description Given a binary string consisting of '0's and '1's,
 * rearrange the string such that all '0's appear at the beginning, followed by
 * all '1's. Print the modified binary string.
 * 
 * Input format A binary string containing only '0's and '1's.
 * 
 * Output format The modified binary string with '0's at the beginning and '1's
 * at the end.
 * 
 * Sample Input 1 0101010101
 * 
 * Sample Output 1 0000011111
 * 
 * Explanation By doing above operation, all zeroes occupies front place
 * therefore resulting string becomes 0000011111.
 * 
 * Constraints The input binary string will have a length between 1 and 10^3.
 */
