package dsa1.session1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class CountVowels {

	// NOTE: Please do not modify this function
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();

		int vowels = countVowels(str);
		System.out.println(vowels);
	}

	// TODO: Implement this method
	static int countVowels(String str) {
		str = str.toLowerCase();
		char[] strCharArr = str.toCharArray();
		int count = 0;
		List<Character> vowels = new ArrayList<>();
		vowels.addAll(Arrays.asList('a', 'e', 'i', 'o', 'u'));

		for (char c : strCharArr) {
			if (vowels.contains(c)) {
				count++;
			}
		}
		return count;
	}
}

/*
 * Problem Description Given a string, count the total number of vowels present
 * in that string.
 * 
 * Note: The string contains uppercase and lowercase english alphabets only.
 * 
 * Input format One line of input, which contains the given string.
 * 
 * Output format Print the total number of vowels.
 * 
 * Sample Input 1 language
 * 
 * Sample Output 1 4
 * 
 * Explanation 1 There are a total of 4 vowels in the string "language" i.e.
 * 'a', 'u', 'a', 'e'.
 * 
 * Constraints 0 < Length of string < 100
 */