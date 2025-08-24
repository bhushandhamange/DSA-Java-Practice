package dsa1.session9;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class UniqueStringDebug {

	public static int check(String s) {

		// HashMap <Character , Integer> M = new HashMap<Character , Integer> ();
		List<Character> lst = new ArrayList<>();

		Set<Character> st = new HashSet<>();
		int n = s.length();

		for (int i = 0; i < n; ++i) {
			lst.add(s.charAt(i));
			st.add(s.charAt(i));
		}

		if (st.size() == lst.size()) {
			return 1;
		} else {
			return 0;
		}

	}

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int t = 1;
		while (t-- > 0) {
			String s = new String();
			s = sc.next();
			int flag = check(s);
			if (flag == 1) {
				System.out.print("Yes");
			} else
				System.out.print("No");
		}
		return;
	}
}

/*
 * Problem Description Given a string S.Implement an algorithm to determine if a
 * string has all unique characters.
 * 
 * Input format A single line that contains the string S.
 * 
 * Output format Print "Yes"(without quotes) if S has all unique characters
 * "No"(without quotes) otherwise.
 * 
 * Sample Input 1 abcd
 * 
 * Sample Output 1 Yes
 * 
 * Explanation All characters in "abcd" are unique.
 * 
 * Sample Input 2 abca
 * 
 * Sample Output 2 No
 * 
 * Explanation All characters in "abca" are not unique, character 'a' repeats
 * two times.
 * 
 * Constraints 1 <= length(S) <= 100000 S contains only english alphabetic
 * characters.
 */