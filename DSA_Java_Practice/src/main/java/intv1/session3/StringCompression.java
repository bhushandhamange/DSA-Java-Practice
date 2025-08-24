package intv1.session3;

import java.util.Scanner;

public class StringCompression {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s = scan.next();

		System.out.println(compressString(s));
	}

	public static String compressString(String s) {
		char[] chr = s.toCharArray();
		StringBuilder sb = new StringBuilder();

		char prev = s.charAt(0);
		int count = 1;

		for (int i = 1; i < chr.length; i++) {
			char curr = s.charAt(i);

			if (curr == prev) {
				count++;
			} else {
				sb.append(prev);
				sb.append(count);
				count = 1;
				prev = curr;
			}
		}

		sb.append(prev);
		sb.append(count);

		if (s.length() < sb.length()) {
			return s;
		} else {
			return sb.toString();
		}
	}
}

/*
 * Problem Description You are given a string S you have to implement a function
 * to perform basic string compression using the counts of repeated characters.
 * If the "compressed" string would not become smaller than the original string,
 * your function should return the original string. You can assume the string
 * has only uppercase and lowercase letters (a - z).
 * 
 * Input format A single line that contains the string S.
 * 
 * Output format A single line that represents the compressed string as given in
 * the problem.
 * 
 * Sample Input 1 aabccccc
 * 
 * Sample Output 1 a2b1c5
 * 
 * Explanation First 'a' repeats two times then 'b' doesn't repeats then 'c'
 * repeats two times.
 * 
 * Constraints 1 <= length(S) <= 1000
 */