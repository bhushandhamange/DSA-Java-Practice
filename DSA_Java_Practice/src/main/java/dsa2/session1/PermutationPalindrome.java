package dsa2.session1;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PermutationPalindrome {

	public static int isPermutationPalindrome(String s) {
		char[] chr = s.toCharArray();
		Map<Character, Integer> map = new HashMap<>();

		for (char c : chr) {
			if (map.containsKey(c)) {
				map.put(c, map.get(c) + 1);
			} else {
				map.put(c, 1);
			}
		}

		int oddFreqCount = 0;

		for (Character c : map.keySet()) {
			if (!(map.get(c) % 2 == 0))
				oddFreqCount++;
			if (oddFreqCount > 1)
				return 0;
		}
		return 1;
	}

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);
		int t = 1;
		t = sc.nextInt();
		sc.nextLine();
		while (t > 0) {
			t--;
			String s = new String();
			s = sc.next();

			int flag = isPermutationPalindrome(s);
			if (flag == 1) {
				System.out.println("True");
			} else {
				System.out.println("False");
			}
		}
	}
}

/*
 * Problem Description Given a string S which consists of both lowercase and
 * uppercase alphabetical letters, you have to write a function to check if
 * string S is a permutation of a palindrome or not. Note: Characters are case
 * sensitive i.e. ‘a’ is not the same as ‘A’.
 * 
 * Input format First line contains an integer representing the value of T, the
 * number of test cases.
 * 
 * In next T lines each line contains the string S.
 * 
 * Output format For each test case, print "True"(without quotes) if it is a
 * permutation of a palindrome and "False" otherwise.
 * 
 * Constraints 1 <= T <= 10
 * 
 * 1 <= length(S) <= 100000
 * 
 * Sample Input 1 3
 * 
 * nnaamm
 * 
 * hello
 * 
 * Aab
 * 
 * Sample Output 1 True
 * 
 * False
 * 
 * False
 * 
 * Explanation 1 nnaamm is a permutation of namman, which is a palindrome
 * 
 * hello is not a permutation of any palindrome
 * 
 * Aab is not a permutation of any palindrome
 */
