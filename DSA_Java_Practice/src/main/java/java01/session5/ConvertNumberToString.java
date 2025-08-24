package java01.session5;

public class ConvertNumberToString {

	public static String numberToString(int num) {
		return String.valueOf(num);
	}

	public static void main(String args[]) {

		assert (numberToString(11).equals("11")) : "Expect \"11\" when num=11";
		System.out.println("All test cases in main function passed");

	}
}

/*
Problem Description
Given a number, convert it into a string.


Hint:

Explore direct ways such as using the String.valueOf() method and StringBuilder.

Explore indirect ways such as concatenation of int with an empty string.


Sample Input 1

> 100

Sample Output 1

"100"
*/
