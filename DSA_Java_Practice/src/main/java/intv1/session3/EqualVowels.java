package intv1.session3;

import java.util.Scanner;

public class EqualVowels {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String str = scan.next();

		System.out.println(equalVowels(str));
	}

	public static int equalVowels(String s) {
		// Set of vowels
		String vowels = "aeiou";

		int vowelCount = 0;
		int consonantCount = 0;

		// Count vowels and consonants in the string
		for (char c : s.toCharArray()) {
			if (vowels.contains(String.valueOf(c))) {
				vowelCount++;
			} else {
				consonantCount++;
			}
		}

		// Calculate the absolute difference between vowel and consonant counts
		int diff = Math.abs(vowelCount - consonantCount);

		return diff;
	}
}

/*
 * Problem Description Given a string, determine the minimum number of
 * operations needed to make the count of consonants equal to the count of
 * vowels. Operation - You can delete any character from the string.
 * 
 * Input format A string containing only lowercase letters.
 * 
 * Output format An integer representing the minimum number of operations.
 * 
 * Sample Input 1 helloworld
 * 
 * Sample Output 1 4
 * 
 * Explanation Vowel Count: 3 Consonant Count: 7 You can delete any 4 consonants
 * from the string.
 * 
 * Constraints The input string will have a length between 1 and 10^3.
 */