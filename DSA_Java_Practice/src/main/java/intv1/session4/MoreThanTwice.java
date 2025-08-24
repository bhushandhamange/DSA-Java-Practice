package intv1.session4;

import java.util.LinkedHashMap;
import java.util.Scanner;

public class MoreThanTwice {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		printChars(s);
	}

	public static void printChars(String s) {
		s = s.toLowerCase();
		LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();
		for (char c : s.toCharArray()) {
			map.put(c, map.getOrDefault(c, 0) + 1);
		}

		int count = 0;

		for (char c : map.keySet()) {
			if (map.get(c) > 1) {
				count++;
				System.out.print(c + " ");
			}
		}

		if (count == 0) {
			System.out.print("None");
		}
	}
}

/*
 * Problem Description Given a string 's', identify all characters in a string
 * that occur more than once. You can output the characters in any order.
 * 
 * Ignore the case of characters. If no character occurs more than once print
 * "None".
 * 
 * Input format First line contains a string 's'.
 * 
 * Output format Print all characters (in lowercase) in a string that occur more
 * than once in any order. Print "None" if no character occurs more than once.
 * 
 * Sample Input 1 Hello there
 * 
 * Sample Output 1 h e l
 * 
 * Explanation The characters 'h', 'e' and 'l' occur 2, 3, 2 times respectively.
 * 
 * Constraints 1 <= s.length <= 1000
 */
