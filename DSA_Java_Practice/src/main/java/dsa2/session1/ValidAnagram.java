package dsa2.session1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ValidAnagram {

	public boolean validAnagram(String s, String t) {

		if (s.length() != t.length()) {
			return false;
		}
		boolean result = true;

		char[] chrS = s.toCharArray();
		char[] chrT = t.toCharArray();

		// Map<Character, Integer> mapS = new HashMap<>();
		// Map<Character, Integer> mapT = new HashMap<>();

		// for (char c : chrS){
		// mapS.put(c, mapS.getOrDefault(c,0)+1);
		// }
		// for (char c : chrT){
		// mapT.put(c, mapT.getOrDefault(c,0)+1);
		// }

		// System.out.println(mapS);
		// System.out.println(mapT);

		// for (char c : mapS.keySet()) {
		// if (!mapT.containsKey(c) || mapS.get(c) != mapT.get(c)){
		// result = false;
		// break;
		// }
		// }

		int[] charCount = new int[128];

		for (char c : chrS) {
			charCount[c]++;
		}

		for (char c : chrT) {
			charCount[c]--;
		}

		for (int count : charCount) {
			if (count != 0) {
				result = false;
				break;
			}
		}

		return result;
	}

	public static void main(String[] args) throws IOException {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		String s = in.readLine();
		String t = in.readLine();

		boolean result = new ValidAnagram().validAnagram(s, t);
		System.out.print(String.valueOf(result));
	}
}

/*
 * Problem Description Given two strings s and t, write a function to determine
 * if t is an anagram of s.
 * 
 * Note: You may assume the string contains only lowercase alphabets.
 * 
 * Note:- There's a test case where both the strings are empty but the js
 * compiler is treating one as empty and other as undefined. So, update the
 * readline function accordingly.
 * 
 * Input format You will be given two strings in two separate lines.
 * 
 * Output format Print "true" if both the strings are anagram otherwise “false”.
 * 
 * Constraints Length of string <= 100000
 * 
 * Sample Input 1 anagram
 * 
 * nagaram
 * 
 * Sample Output 1 true
 * 
 * Sample Input 2 rat
 * 
 * car
 * 
 * Sample Output 2 false
 */