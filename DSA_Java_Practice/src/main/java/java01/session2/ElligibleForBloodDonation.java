package java01.session2;

public class ElligibleForBloodDonation {

	public static String checkBloodDonationEligiblity(int age, int weight) {
		if (age < 18) {
			return "UnderAge";
		} else if (weight <= 50) {
			return "NotEligible";
		} else {
			return "Eligible";
		}
	}

	public static void main(String args[]) {
		assert (checkBloodDonationEligiblity(25, 55) == "Eligible") : "Expect Eligible for a = 25, b = 55";
		System.out.println("All test cases in main function passed");

	}
}

/*
Problem Description
A blood donation campaign is happening. To donate blood, you need to be 18 years old or older and weigh over 50 kilograms. People under 18 can't donate because they're too young. Also, you can't donate blood if you weigh 50 kilograms or less.


Implement the function checkBloodDonationEligiblity() that

Accepts two integer arguments an age and a weight representing the age and weight of a person respectively.

Returns a string

"UnderAge", if the age is less than 18

Else if age is greater than or equal to 18, and

If weight is less than or equal to 50, return "NotEligible",

If weight is greater than 50, return 'Eligible
*/