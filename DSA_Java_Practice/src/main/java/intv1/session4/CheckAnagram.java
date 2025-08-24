package intv1.session4;

import java.util.HashMap;
import java.util.Scanner;

public class CheckAnagram {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s1 = sc.nextLine();
		String s2 = sc.nextLine();

		if (isAnagram(s1, s2)) {
			System.out.println("Yes");
		} else {
			System.out.println("No");
		}
	}

	public static boolean isAnagram(String s1, String s2) {
		HashMap<Character, Integer> map1 = new HashMap<>();
		HashMap<Character, Integer> map2 = new HashMap<>();

		for (Character c : s1.toCharArray()) {
			map1.put(c, map1.getOrDefault(c, 0) + 1);
		}

		for (Character c : s2.toCharArray()) {
			map2.put(c, map2.getOrDefault(c, 0) + 1);
		}

		for (Character c : map1.keySet()) {
			if (map1.get(c) != map2.get(c))
				return false;
		}

		return true;
	}
}

/*
 * Problem Description Given two strings 'a' and 'b', you need to check whether
 * string 'a' and 'b' are Anagrams. The string 'a' and 'b' may have different
 * lengths. All characters present in the strings are in lowercase.
 * 
 * An Anagram of a string is a string that contains the same characters with a
 * different (or the same) ordering.
 * 
 * Input format First line contains a string, string 'a'.
 * 
 * Second line contains a string, string 'b'.
 * 
 * Output format If the given string 'a' is an anagram of string 'b', print
 * "Yes" else “No”
 * 
 * Sample Input 1 listen
 * 
 * silent
 * 
 * Sample Output 1 Yes
 * 
 * Explanation The string 'silent' contains all the characters present in the
 * string 'listen'.
 * 
 * Sample Input 2 hello
 * 
 * world
 * 
 * Sample Output 2 No
 * 
 * Explanation The string 'world' does not contain all the characters present in
 * the string 'hello’'.
 * 
 * Constraints 1 <= a.length ,b.length <= 1000
 */
