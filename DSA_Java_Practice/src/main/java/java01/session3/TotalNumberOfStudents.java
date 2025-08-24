package java01.session3;

public class TotalNumberOfStudents {

	static int totalStudents(int[][] matrix) {
        int total = 0;
        for (int i = 0; i < matrix.length ; i++){
            for (int j = 0; j < matrix[i].length; j++){
                total = total + matrix[i][j];
            }
        }
        return total;
    }

    public static void main(String args[]) {
        int arr[][] = { { 1, 0 }, { 0, 1 } };
        assert (totalStudents(arr) == 2) : "Expect 2 for arr[][] = { { 1, 0 }, { 0, 1 } }";
        System.out.println("All test cases in main function passed");

    }
}

/*
Problem Description
In a school, the number of students per class are represented as an n * m matrix. Each row represents one grade with each column representing a separate section of that grade.


Given **one such matrix**, return the **total number of students** in the school.
Hint:

To iterate through 2D arrays, use nested loops.

Iterate through the array and compute the sum of all elements.


Sample Input 1

> [ [ 23,48 ] , [ 12,18 ] ]

Sample Output 1

101

Explanation 1
Adding all the students, we get 23 + 48 + 12 + 18 = 101 !
*/
