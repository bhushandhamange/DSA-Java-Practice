package wba2.session1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class LongestCommonPrefix {

	public String longestCommonPrefix(String[] strs) {
		String longestPrefix = "";
		if (strs.length == 0) {
			return longestPrefix;
		}
		String firstWord = strs[0];
		for (int i = 0; i < firstWord.length(); i++) {
			char prefix = firstWord.charAt(i);
			boolean matchfound = true;
			for (int j = 1; j < strs.length; j++) {
				if (i < strs[j].length()) {
					if (!(strs[j].charAt(i) == prefix)) {
						matchfound = false;
						break;
					}
				}
			}
			if (matchfound) {
				longestPrefix = longestPrefix + prefix;
			} else {
				break;
			}
		}
		return longestPrefix;
	}

	public static void main(String[] args) throws IOException {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		String[] strings = in.readLine().split(" ");
		String prefixString = new LongestCommonPrefix().longestCommonPrefix(strings);
		System.out.print(prefixString);
	}
}

/*
Problem Description
Write a function to find the longest common prefix string amongst an array of strings.

If there is no common prefix, return an empty string "".

Input format
You ‘ll be given space-separated strings.

Output format
Output the longest common prefix amongst the array of strings. If there is no common prefix, return an empty string "".

Sample Input 1
flower flow flight

Sample Output 1
fl

Explanation 1
fl is common in all three strings

Sample Input 2
dog racecar car

Sample Output 2
""

Explanation 2
There is no common prefix.Print an empty string
*/