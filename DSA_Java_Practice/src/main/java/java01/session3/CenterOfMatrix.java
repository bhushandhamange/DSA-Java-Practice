package java01.session3;

public class CenterOfMatrix {

	public static void main(String args[]) {

		assert (matrixCenter(new int[][] { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } }) == 5)
				: "Expect 5 from { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } }";
		System.out.println("All test cases in main function passed");

	}

	public static Integer matrixCenter(int[][] m) {

		int rowLength = m.length;
		int colLength = m[0].length;

		if ((rowLength % 2 == 0) || (colLength % 2 == 0)) {
			return null;
		} else {
			int rowCenter = (rowLength / 2);
			int colCenter = (colLength / 2);
			return m[rowCenter][colCenter];
		}

	}
}

/*
 Problem Description
Given a 2D matrix, return the element at the center of the matrix. If there is no center, return null.


Hint: Both the row length and the column length of the matrix have to be odd, in order to have a center. Else it has no center.

Hint: Come up with the logic and use conditionals to get the required output.


Sample Input 1
[{1,2,3},{4,5,6},{7,8,9}]

Sample Output 1
5

Explanation 1
We get row length and column length equal to 3. The center will be (1,1) and its value is 5.


Sample Input 2
[{1,2},{8,9}]

Sample Output 2
null

Explanation 2
We don't have a center as both row and column length is even. thus the output = null. 
*/
