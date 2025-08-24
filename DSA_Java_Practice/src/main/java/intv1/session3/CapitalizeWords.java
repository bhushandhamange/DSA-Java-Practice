package intv1.session3;

import java.util.Scanner;

public class CapitalizeWords {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s = scan.nextLine();
		System.out.println(capitalizeWords(s));
	}

	public static String capitalizeWords(String str) {
		String[] strList = str.split(" ");

		for (int i = 0; i < strList.length; i++) {
			char[] chars = strList[i].toCharArray();

			String newWord = "";
			for (int j = 0; j < chars.length; j++) {
				if (j == 0) {
					newWord = newWord + Character.toUpperCase(chars[j]);
				} else {
					newWord = newWord + chars[j];
				}
			}
			strList[i] = newWord;
		}
		return String.join(" ", strList);
	}
}

/*
 * Problem Description Print a version of a given string with the first letter
 * of all words in the string being capitalized. All words in the string will be
 * separated by a single space.
 * 
 * Input format First line contains a string 's'.
 * 
 * Output format Output the expected string.
 * 
 * Sample Input 1 hello world
 * 
 * Sample Output 1 Hello World
 * 
 * Explanation Characters 'h' and 'w' were capitalized.
 * 
 * Constraints 1 <= s.length <= 1000
 */