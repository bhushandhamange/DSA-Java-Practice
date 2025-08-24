package dsa1.session9;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class CountVowelsDebug {

	// NOTE: Please do not modify this function
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		Map<Character, Integer> result = countVowels(str);
		for (Map.Entry<Character, Integer> entry : result.entrySet()) {
			System.out.println(entry.getKey() + " " + entry.getValue());
		}
	}

	public static Map<Character, Integer> countVowels(String s) {
		Map<Character, Integer> map = new TreeMap<>();
		int n = s.length();
		for (int i = 0; i < n; ++i) {
			char c = s.charAt(i);
			if (isVowel(c)) {
				map.put(c, map.getOrDefault(c, 0) + 1);
			}
		}
		return map;
	}

	public static boolean isVowel(char c) {
		return "AaEeIiOoUu".indexOf(c) != -1;
	}
}

/*
 * Problem Description Given a string count the frequency of each vowel in it.
 * 
 * Input format First line contains the given string.
 * 
 * Output format Print the vowel and their count.
 * 
 * Sample Input 1 Axxxxx aaa aeu avvvv bbbbbbbzz
 * 
 * Sample Output 1 A 1 a 5 e 1 u 1
 * 
 * Explanation Number of 'A' = 1 Number of 'a' = 5 Number of 'e' = 1 Number of
 * 'u' = 1
 * 
 * Constraints 0 < Length of string < 100
 */