package wba3.session1;

import java.util.Scanner;

public class StringCompression {
	public static String compress(String s) {
		char[] charArr = s.toCharArray();
		StringBuilder compressedString = new StringBuilder();

		int count = 0;
		char c = '\0';
		char prevChar = '\0';
		char currChar = '\0';

		for (int i = 0; i < charArr.length; i++) {
			c = charArr[i];

			if (count == 0) {
				prevChar = c;
				currChar = c;
			} else {
				prevChar = currChar;
				currChar = c;
			}

			if (currChar == prevChar) {
				count++;
			} else {
				compressedString.append(prevChar);
				compressedString.append(count);
				count = 0;
				i = i - 1;
			}
		}

		compressedString.append(prevChar);
		compressedString.append(count);

		if (compressedString.length() < s.length())
			return compressedString.toString();
		else
			return s;
	}

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String s = new String();
		s = sc.next();

		int n = s.length();
		String ans = compress(s);
		System.out.print(ans);
	}
}

/*
 * Problem Description You are given a string S and you have to implement a
 * function to perform basic string compression, using the counts of repeated
 * characters.
 * 
 * If the "compressed" string would not become smaller than the original string,
 * your function should return the original string.
 * 
 * You can assume the string has only uppercase and lowercase letters (a - z).
 * 
 * 
 * Input format A single line that contains the string S.
 * 
 * 
 * Output format A single line that represents the compressed string as
 * specified in the problem.
 * 
 * 
 * Sample Input 1 aabccccc
 * 
 * 
 * Sample Output 1 a2b1c5
 * 
 * 
 * Explanation 1 First 'a' repeats two times, then 'b' repeats once, then 'c'
 * repeats two times.
 * 
 * 
 * Constraints 1 <= length(S) <= 100000
 */