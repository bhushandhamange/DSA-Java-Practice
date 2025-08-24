package java01.session6;

import java.util.Arrays;
import java.util.LinkedHashSet;

public class RemoveDuplicatesFromArray {

	static int[] distinctNumbers(int[] arr) {

		LinkedHashSet<Integer> disti = new LinkedHashSet<>();

		for (int i = 0; i < arr.length; i++) {
			disti.add(arr[i]);
		}

		int[] distArr = new int[disti.size()];

		int j = 0;

		for (int i : disti) {
			distArr[j] = i;
			j++;
		}

		return distArr;
	}

	public static void main(String args[]) {
		assert Arrays.equals(new int[] { 3, 2, 1, 11 }, distinctNumbers(new int[] { 3, 2, 3, 3, 1, 11, 11, 1, 2, 3 }))
				: "Expect {3, 2, 1, 11} for arr={ 3, 2, 3, 3, 1, 11, 11, 1, 2, 3 }";
		System.out.println("All test cases in main function passed");
	}
}

/*
Problem Description
Given an array consisting of integers, remove all duplicates from the array and return an array of distinct numbers. The array must have values in the same order as seen in the given array. Thus, no sorting should be done.


Hint: Use a loop to iterate over the input array. Use a HashSet to maintain the values that have already been seen. If the value is not yet seen, add it to the result array as well. Return this result array.

Hint: You could potentially also use a LinkedHashSet which maintains the insertion order.

Hint: Read through the documentation to understand about LinkedHashSet - https://www.programiz.com/java-programming/linkedhashset


Sample Input 1
{1,1,3,2,2,3,0}

Sample Output 1
{1,3,2,0}

Explanation 1
Output consists of unique values maintaining the order of insertion.
*/
