package wba0.session10;

import java.util.Scanner;

public class CapitalizeFirstCharacter {
	// NOTE: Please do not modify this function
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();

		String captStr = capitaliseBasic(str);
		System.out.println(captStr);
	}

	// TODO: Implement this method
	static String capitaliseBasic(String str) {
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
Problem Description
Given a paragraph of words, capitalize the first character of each word and return the paragraph.

Input format
First line contains a string - The paragraph.

Output format
Print the paragraph after capitalizing each word.

Sample Input 1
the quick Brown fox jumps over The lazy dog.

Sample Output 1
The Quick Brown Fox Jumps Over The Lazy Dog.

Explanation
Each word has it’s first character capitalized

Constraints
Length of paragraph < 100.

The paragraph contains spaces, lowercase and uppercase characters.
*/