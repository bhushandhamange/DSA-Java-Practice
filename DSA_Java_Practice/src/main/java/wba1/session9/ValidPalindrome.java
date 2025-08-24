package wba1.session9;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ValidPalindrome {

	// Implement your solution by completing the below function
	public String isPalindrome(String s) {

		String str = s.replaceAll("[^a-zA-Z0-9]", ""); // remove special characters

		String originalStr = str.toUpperCase().replace(" ", "");
		// System.out.println(originalStr);

		String reversedStr = "";

		for (int i = 0; i < originalStr.length(); i++) {
			reversedStr = originalStr.charAt(i) + reversedStr;
		}
		// System.out.println(reversedStr);

		if (originalStr.equals(reversedStr)) {
			return "true";
		} else {
			return "false";
		}
	}

	public static void main(String[] args) throws IOException {
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		String line = in.readLine();

		String result = new ValidPalindrome().isPalindrome(line);
		System.out.print(result);
	}
}

/*
 Problem Description
Given a string, determine if it is a palindrome, considering only alphanumeric characters and ignoring cases.

Note:

For the purpose of this problem, we define empty string as valid palindrome.

Input format
A single line that contains the string S.

Output format
Print "true"(without quotes) if it is valid Palindrome "false"(without quotes) otherwise.

Sample Input 1
A man, a plan, a canal: Panama

Sample Output 1
true

Explanation 1
The given string is palindrome when considering only alphanumeric characters.

Sample Input 2
race a car

Sample Output 2
false

Explanation 2
The given string is not a palindrome when considering alphanumeric characters.

Constraints
1 <= length(S) <= 1000
*/
