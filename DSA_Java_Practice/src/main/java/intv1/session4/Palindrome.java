package intv1.session4;

import java.util.HashMap;
import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();

		if (isPalindrome(s)) {
			System.out.println("Yes");
		} else {
			System.out.println("No");
		}
	}

	static boolean isPalindrome(String s) {

		s = s.toLowerCase();
		HashMap<Character, Integer> map = new HashMap<>();

		for (char c : s.toCharArray()) {
			map.put(c, map.getOrDefault(c, 0) + 1);
		}

		int countOdd = 0;

		for (int freq : map.values()) {
			if (freq % 2 != 0) {
				countOdd++;
			}
		}
		return countOdd <= 1;
	}
}

/*
 * Problem Description Given a string s, print "Yes" if the string can be a
 * palindrome after rearranging the letters in the String, else “No”. Ignore the
 * case.
 * 
 * A palindromic string is one that reads the same forwards and backwards, such
 * as "radar" or "level."
 * 
 * Input format First line contains a string 's' consisting of uppercase and
 * lowercase letters.
 * 
 * Output format Print "Yes" if the string can be a palindrome after rearranging
 * the letters in the string, otherwise, print "No".
 * 
 * Sample Input 1 aAb
 * 
 * Sample Output 1 Yes
 * 
 * Explanation Swapping 'A' and 'b' in the string will result in a palindromic
 * string 'abA' ('a' = 'A' as we are ignoring the case).
 * 
 * Sample Input 2 ABC
 * 
 * Sample Output 2 No
 * 
 * Explanation "ABC" cannot be converted into a palindromic string.
 * 
 * Constraints 1 <= s.length <= 1000
 */
