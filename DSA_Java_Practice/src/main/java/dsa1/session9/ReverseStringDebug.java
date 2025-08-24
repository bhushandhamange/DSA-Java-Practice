package dsa1.session9;

import java.util.Scanner;
import java.util.Stack;

public class ReverseStringDebug {

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		String ans = reverseString(s);
		System.out.println(ans);
		sc.close();
	}

	static String reverseString(String s) {

		Stack<Character> stack = new Stack<>();
		for (char ch : s.toCharArray()) {
			stack.push(ch);
		}
		StringBuilder ans = new StringBuilder();

		while (stack.size() > 0) {
			ans.append(stack.pop());
		}
		return ans.toString();
	}
}

/*
 * Problem Description Write a function that reverses a string.
 * 
 * Input format First line will be a single string
 * 
 * Output format Print the reverse of the string in a single line.
 * 
 * Sample Input 1 abc
 * 
 * Sample Output 1 cba
 * 
 * Explanation Reverse of string abc is cba
 * 
 * Sample Input 2 aaa
 * 
 * Sample Output 2 aaa
 * 
 * Explanation Reverse of string aaa is aaa
 * 
 * Constraints 1<=size(S)<=200000
 */