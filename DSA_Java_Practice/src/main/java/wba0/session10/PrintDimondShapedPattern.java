package wba0.session10;

import java.util.Scanner;

public class PrintDimondShapedPattern {

	// NOTE: Please do not modify this function
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();

		String[] pattern = diamondPrinting(n);

		for (int i = 0; i < 2 * n - 1; i++)
			System.out.println(pattern[i]);

	}

	// TODO: Implement this method
	static String[] diamondPrinting(int n) {
		String[] pattern = new String[2 * n - 1];
		int p = 0;
		for (int i = 1; i <= n; i++) {
			String s = "";
			for (int j = 1; j <= i; j++) {
				s = s + "* ";
			}
			pattern[p] = s;
			p = p + 1;
		}

		for (int i = n - 1; i >= 1; i--) {
			String s = "";
			for (int j = 1; j <= i; j++) {
				s = s + "* ";
			}
			pattern[p] = s;
			p = p + 1;
		}
		return pattern;
	}
}

/*
Problem Description
Given a number n, you have to print a diamond-shaped pattern with 2n-1 rows using '*', with the i’th row having i asterisks for i <= n and 2n-i asterisks for i > n. (i starts at 1)

For eg. if n = 5, the pattern will be:

*
**
***
****
*****
****
***
**
*

Input format
One line of input, containing an integer - n.

Output format
Print the pattern as described.

Sample Input 1
5

Sample Output 1
image

Constraints
0 < n < 100
*/
