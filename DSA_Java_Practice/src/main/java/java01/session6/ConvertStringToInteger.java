package java01.session6;

public class ConvertStringToInteger {

	static int typeConversion(String s) {
		return Integer.parseInt(s);
	}

	public static void main(String args[]) {
		String s = "123";
		assert (typeConversion(s) == 123) : "Expect 123 for s = \"123\"";
		System.out.println("All test cases in main function passed");

	}
}

/*
Problem Description
Given a number in the form of a string, convert it into an integer. It is guaranteed that the input will always be a valid integer.


Hint:

Explore the Integer.parseInt() method to convert string to integer. Read through the standard documentation for this.

Sample Input 1

> "123"

Sample Output 1

123

Sample Input 2

> "-13"

Sample Output 2

-13
*/
