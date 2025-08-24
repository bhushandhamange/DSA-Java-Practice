package java01.session3;

public class CreatePhoneNumber {
	
	public static String createPhoneNumber(int[] a) {
		String phoneNumber = "";
		for (int i = 0; i < a.length; i++) {
			phoneNumber = phoneNumber + String.valueOf(a[i]);
		}
		return phoneNumber;
	}

	public static void main(String args[]) {
		assert (createPhoneNumber(new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 0 }).equals("1234567890"))
				: "Expect 1234567890 for a = [1, 2, 3, 4, 5, 6, 7, 8, 9, 0]";
		System.out.println("All test cases in main function passed");

	}
}

/*
Problem Description
You are given an array of 10 integers (each integer can be between 0 and 9) as input. You have to return a string of those numbers in the form of a phone number.


Hint:

Use a loop to iterate through the array.

Use a String and concatenate the elements of the array to the string which can be returned.


Sample Input 1

> [ 1, 2, 3, 4, 5, 6, 7, 8, 9, 0]

Sample Output 1

1234567890
*/