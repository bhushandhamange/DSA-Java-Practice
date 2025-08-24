package dsa2.session1;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ReverseWordsInAString {

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		System.out.println(reverseWordsInAString(s));
		sc.close();
	}

	static String reverseWordsInAString(String s) {
		StringBuilder reverse = new StringBuilder();
		List<String> list = Arrays.asList(s.trim().split("\\s+"));

		for (int i = list.size() - 1; i >= 0; i--) {
			reverse.append(list.get(i));
			if (i > 0) {
				reverse.append(" ");
			}
		}
		return reverse.toString();
	}
}

/*
 * Problem Description A word is defined as a sequence of non-space characters.
 * The words in s will be separated by at least one space.
 * 
 * Return a string of the words in reverse order concatenated by a single space.
 * 
 * Note that s may contain leading or trailing spaces or multiple spaces between
 * two words.
 * 
 * The returned string should only have a single space separating the words.
 * 
 * Do not include any extra spaces.
 * 
 * Input format String s.
 * 
 * Output format The function should return a string of the words in reverse
 * order concatenated by a single space.
 * 
 * Sample Input 1 hello world
 * 
 * Sample Output 1 world hello
 * 
 * Explanation The given words after being reversed gives:world hello
 * 
 * Your reversed string should not contain leading or trailing spaces.
 * 
 * Constraints 1 <= s.length <= 10^5
 * 
 * s contains English letters (upper-case and lower-case), digits, and spaces '
 * '.
 * 
 * There is at least one word in s.
 */