package dsa1.session9;

import java.util.Scanner;

public class CapitaliseDebug {

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		StringBuilder result = new StringBuilder();

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch >= 'a' && ch <= 'z') {
				ch = (char) (ch - 32);
			}
			result.append(ch);
		}

		System.out.println(result.toString());
	}
}

/*
 * Problem Description Given a string, convert lowercase to uppercase without
 * using any inbuilt function.
 * 
 * Input format First line contains a string.
 * 
 * Output format Print the required string.
 * 
 * Sample Input 1 hello WOrld
 * 
 * Sample Output 1 HELLO WORLD
 * 
 * Explanation Here the lowercase letters in the string "hello WOrld" are
 * converted to uppercase letters resulting in the output "HELLO WORLD".
 * 
 * Constraints Length the string < 100
 */
