package java01.session2;

public class NumberOfCentury {
	
	public static int findCenturyFromYear(int a) {
		int quo = a / 100;
		int rem = a % 100;

		if (rem >= 1) {
			return quo + 1;
		} else {
			return quo;
		}
	}

	public static void main(String args[]) {
		assert (findCenturyFromYear(1705) == 18) : "Expect 18 for a = 1705";
		System.out.println("All test cases in main function passed");

	}
}
