package intv1.session4;

import java.util.LinkedHashMap;
import java.util.Scanner;

public class OccuranceOfEachCharacter {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();

		printCharacterFrequency(str);
	}

	public static void printCharacterFrequency(String s) {
		s = s.toLowerCase();
		LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

		for (Character c : s.toCharArray()) {
			map.put(c, map.getOrDefault(c, 0) + 1);
		}

		for (Character c : map.keySet()) {
			System.out.println(c + " " + map.get(c));
		}
	}
}

/*
 * Problem Description Print how many times each character has occurred,
 * irrespective of whether the character is in lowercase or uppercase in a given
 * string. You can output the characters with their frequencies in any order.
 * 
 * Input format First line contains a string 's'.
 * 
 * Output format Output each unique character, with their frequencies separated
 * by space, in separate lines.
 * 
 * Sample Input 1 Hello
 * 
 * Sample Output 1 h 1
 * 
 * e 1
 * 
 * l 2
 * 
 * o 1
 * 
 * Explanation Each character is printed alongside it's frequency.
 * 
 * Constraints 1 <= s.length() <= 1000
 */
