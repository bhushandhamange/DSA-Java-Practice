package wba3.session1;

import java.util.Scanner;

public class SecretAgentII {

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		System.out.println(secretAgentII(s));
	}

	static String secretAgentII(String s) {
		String[] strList = s.split(" ");

		StringBuilder newString = new StringBuilder("");
		StringBuilder word;
		int count = 0;
		for (String s1 : strList) {
			word = new StringBuilder(s1);
			int len = s1.length();
			if (!(len % 2 == 0)) {
				word = word.reverse();
			}
			if (count == 0) {
				newString.append(word);
			} else {
				newString.append(" " + word);
			}
			count++;
		}
		return newString.toString();
	}
}

/*
 * Problem Description Rahul works as a secret agent. He wants to send a message
 * to his teammates and at the same time he doesn’t want anyone else to
 * understand his message, except his teammates.
 * 
 * So, he decided to reverse all the words in the message which have an odd
 * length. Print the final message which he will be sending to his teammates.
 * 
 * 
 * Input format Input message string
 * 
 * 
 * Output format Print the string with all odd length words reversed
 * 
 * 
 * Sample Input 1 One Two three Four
 * 
 * 
 * Sample Output 1 enO owT eerht Four
 * 
 * 
 * Explanation One is of odd length, so reverse it.
 * 
 * Two is of odd length, so reverse it.
 * 
 * three is of odd length, so reverse it.
 * 
 * Four is of even length, so don't reverse it.
 * 
 * 
 * Constraints 1<=message.length<=100
 */
