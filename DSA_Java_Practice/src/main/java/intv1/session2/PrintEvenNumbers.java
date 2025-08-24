package intv1.session2;

import java.util.Scanner;

public class PrintEvenNumbers {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		int n = scan.nextInt();

		printEvenNumbers(n);
	}

	public static void printEvenNumbers(int n) {
		int i = 2;
		while (i <= n) {
			System.out.println(i);
			i = i + 2;
		}
	}
}

/*
 * Problem Description Write a program that takes a positive integer n as input
 * and prints all even numbers from 1 to n (inclusive).
 * 
 * Input format A single positive integer n.
 * 
 * Output format Print even numbers line by line.
 * 
 * Sample Input 1 5
 * 
 * Sample Output 1 2
 * 
 * 4
 * 
 * Explanation 2 and 4 are only even numbers less than or equal to 5.
 * 
 * Sample Input 2 10
 * 
 * Sample Output 2 2
 * 
 * 4
 * 
 * 6
 * 
 * 8
 * 
 * 10
 * 
 * Explanation 2,4,6,8 and 10 are only even numbers less than or equal to 10.
 * 
 * Constraints 2 <= n <= 10^3
 */