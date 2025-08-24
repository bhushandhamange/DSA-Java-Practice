package java01.session3;

public class NthFibonacciNumber {

	static int getNthFibonacciNumber(int N) {

		if (N == 0) {
			return 0;
		}

		int a = 0;
		int b = 1;
		int sum = 0;
		int index = 1;

		while (index < N) {
			sum = a + b;
			a = b;
			b = sum;
			index++;
		}
		return b;
	}

	public static void main(String args[]) {

		assert (getNthFibonacciNumber(3) == 2) : "Expect \"2\" for N = 3";
		assert (getNthFibonacciNumber(4) == 3) : "Expect \"3\" for N = 4";
		System.out.println("All test cases in main function passed");

	}
}

/*
Problem Description
Given an integer n, you have to find the nth fibonacci number. The fibonacci sequence is given by 0,1,1,2,3,5,8,... where 0 and 1 are the 0th and 1st fibonacci numbers respectively and every consecutive number is the sum of the previous two numbers in the sequence.


Hint: Use a loop to iterate and compute the nth fibonacci number. Think about the condition where the loop should end.

Hint: Understand the difference between while and do while loops and try solving using both.


Sample Input 1
3

Sample Output 1
2

Explanation 1
Fibonacci sequence is 0, 1, 1, 2.

Here, the 3rd number is 2 (0 is the 0th number, 1 is the 1st number etc.)


Sample Input 2
6

Sample Output 2
8

Explanation 2
Fibonacci sequence is 0, 1, 1, 2, 3, 5, 8.

Here, 8 is the 6th fibonacci number.
*/
