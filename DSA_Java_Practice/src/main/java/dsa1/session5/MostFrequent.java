package dsa1.session5;

import java.util.HashMap;
import java.util.Scanner;

public class MostFrequent {

	// NOTE: Please do not modify this function
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();

		Object[] ans = mostFrequent(s);
		System.out.println(ans[0] + " " + ans[1]);
	}

	// TODO: Implement this method
	static Object[] mostFrequent(String s) {
		HashMap<Character, Integer> hm = new HashMap<>();
		for (Character c : s.toCharArray()) {
			int freq = hm.getOrDefault(c, 0);
			hm.put(c, freq + 1);
		}

		Integer maxFreq = 0;
		Character ch = '0';

		for (Character c : hm.keySet()) {
			int freq = hm.get(c);

			if (freq > maxFreq) {
				maxFreq = freq;
				ch = c;
			} else if (freq == maxFreq) {
				if (c < ch) {
					ch = c;
				}
			}
		}
		Object[] obj = { ch, maxFreq };
		return obj;
	}
}

/*
 * Problem Description You are given a string which comprises lower case
 * alphabets (a-z), upper case alphabets (A-Z), numbers, (0-9) and special
 * characters like !,-.; etc.
 * 
 * You are supposed to find out which character occurs the maximum number of
 * times and its occurrence count in the given string. If two characters occur
 * equal number of times, you have to output the character with the lower ASCII
 * value.
 * 
 * For example, if your string was: aaaaAAAA, your output would be: A 4, because
 * A has lower ASCII value than a.
 * 
 * Input format One line of input containing the string S.
 * 
 * Output format You will have to output two space separated values:
 * 
 * The character which occurs the maximum number of times.
 * 
 * The number of its occurrence.
 * 
 * Sample Input 1 Statements are unique.
 * 
 * Sample Output 1 e 4
 * 
 * Constraints 1 <= |S| <= 100
 */
