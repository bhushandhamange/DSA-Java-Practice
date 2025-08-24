package intv1.session3;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		String s = scan.next();

		printReverseString(s);
	}

	public static void printReverseString(String s) {
		String s1 = "";
		for (int i = s.length() - 1; i >= 0; i--) {
			s1 = s1 + s.charAt(i);
		}
		System.out.println(s1);
	}
}

/*
 * Problem Description Print the reverse of a given string without using any
 * in-built methods and calls.
 * 
 * Input format First line will be a single string.
 * 
 * Output format Print the reverse of the string in a single line.
 * 
 * Sample Input 1 abc
 * 
 * Sample Output 1 cba
 * 
 * Explanation cba is reverse of abc.
 * 
 * Sample Input 2 aaa
 * 
 * Sample Output 2 aaa
 * 
 * Explanation aaa is reverse of aaa.
 * 
 * Constraints 1<=size(S)<=2000
 */
