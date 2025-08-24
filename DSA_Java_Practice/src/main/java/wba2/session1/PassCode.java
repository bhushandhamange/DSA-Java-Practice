package wba2.session1;

import java.util.Scanner;

public class PassCode {

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String A = sc.nextLine();
		String B = sc.nextLine();
		System.out.println(passCode(A, B));

	}

	static String passCode(String A, String B) {
		int n = A.length();
		int m = B.length();
		int size = 0;
		String rem = "";

		if (n < m) {
			size = n;
			rem = B.substring(n);
		} else {
			size = m;
			rem = A.substring(m);
		}
		String passCode = "";
		for (int i = 0; i < size; i++) {
			passCode = passCode + A.charAt(i) + B.charAt(i);
		}
		return passCode + rem;
	}
}

/*
Problem Description
Rohan is playing a game in which he has got two strings, string A and string B. He needs to generate a passcode to qualify for the next level using those strings. The passcode will be in the form of a string. He needs to take the first character of string A and he should add it to the passcode. After that, he needs to take the first character of string B and he should add it to the passcode. Then he needs to take the second character of string A and he should add it to the passcode, and so on.

He needs to continue the process until there are no letters left in one of either A or B. When this happens, add all the remaining letters of the other string to the passcode. This is the resultant passcode to qualify for the next level, return this.


Input format
First line contains string A.

Second line contains string B


Output format
Return a string(passcode).


Sample Input 1
aaaaa

bbb


Sample Output 1
abababaa


Explanation
First character is A[0] which is a.

Second character is B[0] which is b. Second character is A[1] which is a.

and so on...


Constraints
1<=A.length<=100000

1<=B.length<=100000
*/