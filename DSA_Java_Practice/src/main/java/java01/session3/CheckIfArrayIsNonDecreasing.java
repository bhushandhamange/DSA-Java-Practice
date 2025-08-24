package java01.session3;

public class CheckIfArrayIsNonDecreasing {

	static Boolean nonDecreasingArray(int[] arr) {
		Boolean nonDecreasing = true;
		for (int i = 0; i < arr.length - 1; i++) {
			if (arr[i] <= arr[i + 1]) {

			} else {
				nonDecreasing = false;
				break;
			}
		}
		return nonDecreasing;
	}

	public static void main(String args[]) {

		assert (nonDecreasingArray(new int[] { 1, 2, 3 })) : "Expect true for array = {1, 2, 3}";
		System.out.println("All test cases in main function passed");

	}
}

/*
Problem Description
Given an array, check if the given array is in non decreasing order or not.

Note:

We define an array as non-decreasing if nums[i] <= nums[i + 1] holds for every i such that 0 <= i <= n - 2

Hint:

Use loops to iterate and write an appropriate terminating condition to avoid array index out of bound exception.

At any point while iterating over the array, if you find that the condition of a non-decreasing array is not satisfied, you can immediately return false.


Sample Input 1

> 1 2 3 2

Sample Output 1

false

Explanation 1
Non-decreasing means that the following number should never be smaller than the previous number.

As 3 is followed by 2 which is smaller, the array is not non-decreasing. So the output is false.
*/