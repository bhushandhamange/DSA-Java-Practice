package intv1.session3;

import java.util.HashSet;
import java.util.Scanner;

public class CountSubstring {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		String s = scan.next();

		System.out.println(countUniqueSub(s));
	}

	public static int countUniqueSub(String s) {
		// Use a HashSet to store unique substrings
		HashSet<String> uniqueSubstrings = new HashSet<>();

		// Iterate through all possible substrings
		for (int i = 0; i < s.length(); i++) {
			for (int j = i + 1; j <= s.length(); j++) {
				// Add each substring to the HashSet
				uniqueSubstrings.add(s.substring(i, j));
			}
		}

		// Return the count of unique substrings
		return uniqueSubstrings.size();
	}
}

/*
 * Problem Description Given a string 's', count of all the unique substrings
 * (including the given string) that can be formed from a given string.
 * 
 * Input format First line contains a string 's'.
 * 
 * Output format Print the count of all the unique substrings that can be formed
 * from a given string.
 * 
 * Sample Input 1 abc
 * 
 * Sample Output 1 6
 * 
 * Explanation Substrings "a", "b", "c", "ab", "bc", "abc" can be formed from a
 * given string.
 * 
 * Sample Input 2 aa
 * 
 * Sample Output 2 2
 * 
 * Explanation Substrings "a", "a" and "aa" can be formed from a given string.
 * Since, "a" is repeated twice we consider it only once.
 * 
 * Constraints 1 <= s.length <= 1000
 */
