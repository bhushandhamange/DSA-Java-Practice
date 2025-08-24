package java01.session6;

import java.util.HashMap;
import java.util.Map;

public class CheckIfAnagram {
	
	static boolean isValidAnagram(String s, String t) {
		 
		Map<Character, Integer> m1 = new HashMap<>();
		Map<Character, Integer> m2 = new HashMap<>();
		
		for (int i = 0; i < s.toCharArray().length; i++) {
			if(!m1.containsKey(s.charAt(i))) {
				m1.put(s.charAt(i), 1);
			} else {
				m1.put(s.charAt(i), m1.get(s.charAt(i))+1);
			}
		}
		
		for (int i = 0; i < t.toCharArray().length; i++) {
			if(!m2.containsKey(t.charAt(i))) {
				m2.put(t.charAt(i), 1);
			} else {
				m2.put(t.charAt(i), m2.get(t.charAt(i))+1);
			}
		}
		
		for(Character c : m1.keySet()) {
			if (!(m1.get(c) == m2.get(c))) {
				return false;
			}
		}
		
		return true;
	}

    public static void main(String args[]) {

        String a1 = "anagram";
        String a2 = "nagaram";
        assert (isValidAnagram(a1, a2) == true) : "Expect true for Strings : anagram & nagaram";

        String b1 = "rat";
        String b2 = "car";
        assert (isValidAnagram(b1, b2) == false): "Expect false for Strings : rat & car";
        System.out.println("All test cases in main function passed");

    }
}

/*
Problem Description
Given two strings s and t, write a function to determine if t is an anagram of s.

Note:

You may assume the string contains only lowercase alphabets.

Hint:

One word is an anagram of another if it can be created by rearranging the letters in the other word. The count of frequency of each character should match between the 2 words.

Use a HashMap to iterate over one string and maintain the character frequency. Iterate over the second string and decrement the frequency each time. Remove the character from the map when the count hits zero. Finally, the map should be empty if the two words are anagrams of each other.


Sample Input 1

> anagram

> nagaram

Sample Output 1

true

Explanation 1
Anagram and Nagaram have the same characters, repeating the same number of times. So they are anagrams of each other.


Sample Input 2

> rat

> car

Sample Output 2

false

Explanation 2
Rat and Car are not made up of the same letters occurring the same number of times, so the output is false.
*/