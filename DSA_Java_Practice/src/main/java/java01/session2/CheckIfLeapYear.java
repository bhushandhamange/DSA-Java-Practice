package java01.session2;

public class CheckIfLeapYear {

	public static String checkLeapYear(int year) {
		if ((year % 400 == 0) || ((year % 4 == 0) && (!(year % 100 == 0)))) {
			return "LEAP YEAR";
		} else {
			return "COMMON YEAR";
		}
	}

	public static void main(String args[]) {
		assert (checkLeapYear(2020).equals("LEAP YEAR")) : "Expect LEAP YEAR for year = 2020";
		System.out.println("All test cases in main function passed");
	}
}

/*
 * Problem Description
A year is considered a leap year, if either of the 2 conditions are met:

The year is multiple of 400.

The year is multiple of 4 and not multiple of 100.

Given a year, return "LEAP YEAR" if it's a leap year or return "COMMON YEAR".


Hint: Write down the conditions. Use conditional and logical operators.


Sample Input 1
2020

Sample Output 1
LEAP YEAR

Explanation 1
2020 is divisible by 4 and not by 100, thus it's a LEAP YEAR.
 */
