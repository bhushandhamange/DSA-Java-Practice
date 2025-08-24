package java01.session3;

public class SumOfTwoArrays {
	
	public static int sumOfTwoArrays(int[] arr1, int[] arr2) {
        int sum = 0 ;
        for (int i= 0; i < arr1.length; i++){
            sum = sum + arr1[i];
        }
        for (int i= 0; i < arr2.length; i++){
            sum = sum + arr2[i];
        }
        return sum;
    }

    public static void main(String args[]) {
        assert (sumOfTwoArrays(new int[] { 1, 2, 3 }, new int[] { 4, 5, 6 }) == 21) : "Expect 21 for {1,2,3},{4,5,6}";
        System.out.println("All test cases in main function passed");

    }
}

/*
Problem Description
You are given two arrays. Return the sum of all elements in both arrays.


Hint: Use a new variable sum, which can be used to store and return the sum.

Hint: Explore loops to iterate the arrays one by one and add their values to sum.


Sample Input 1
[1,2,3] [4,5,6]

Sample Output 1
21

Explanation 1
We get 1 + 2+ 3 + 4 + 5 + 6 = 21
*/
