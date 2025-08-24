package dsa2.session1;

import java.util.Scanner;

public class SpiralMatrixII {

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int result[][] = spiralMatrixII(n);

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				System.out.print(result[i][j] + " ");
			}
			System.out.println();
		}
	}

	static int[][] spiralMatrixII(int n) {
		int count = 1;
		int rowStart = 0;
		int colStart = 0;
		int rowEnd = n - 1;
		int colEnd = n - 1;
		int[][] arr = new int[n][n];

		while (count <= n * n) {

			for (int j = colStart; j <= colEnd; j++) {
				arr[rowStart][j] = count;
				count++;
			}
			rowStart++;

			for (int i = rowStart; i <= rowEnd; i++) {
				arr[i][colEnd] = count;
				count++;
			}
			colEnd--;

			for (int j = colEnd; j >= colStart; j--) {
				arr[rowEnd][j] = count;
				count++;
			}
			rowEnd--;

			for (int i = rowEnd; i >= rowStart; i--) {
				arr[i][colStart] = count;
				count++;
			}
			colStart++;
		}

		return arr;
	}
}

/*
 * Problem Description Given an integer A, generate a square matrix filled with
 * elements from 1 to A*A in spiral order. The spiral order will be clockwise in
 * nature starting from (0,0)
 * 
 * Input format One line of input, containing a single integer A.
 * 
 * Output format Print a 2-d matrix of size A x A satisfying the spiral order.
 * 
 * Sample Input 1 3
 * 
 * Sample Output 1 1 2 3
 * 
 * 8 9 4
 * 
 * 7 6 5
 * 
 * Explanation As you can see the matrix goes spirally with each next position
 * incremented by one.
 * 
 * Constraints 1<=A<=1000
 */