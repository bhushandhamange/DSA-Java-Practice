package java01.session6;

public class CalculateAmountSheikhHas {
	
	public static int calculateBankBalance(int n) {
        return Integer.MAX_VALUE - n;
    }

    public static void main(String args[]) {
        int n = 483647;
        assert calculateBankBalance(n) == 2147000000 : "Expect 2147000000 for n = 483647";
        System.out.println("All test cases in main function passed");
    }
}

/*
Problem Description
The Sheikh wants to buy a hotel in Dubai. His bank balance was initially equal to the maximum value of an integer. The amount he spent in the last few days is given as input. You have to calculate how much money is left in his bank account to purchase a hotel?


Hint: Use Integer.MAX_VALUE to find the maximum value of the Integer.


Sample Input 1
483647

Sample Output 1
2147000000

Explanation 1
Reducing 483647 from the maximum value of integer gives 2147000000.


Sample Input 2
0

Sample Output 2
2147483647

Explanation 2
Reducing 0 from the maximum value of integer gives 2147483647
*/