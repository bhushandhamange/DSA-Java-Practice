package wba1.session9;

import java.util.Arrays;
import java.util.Scanner;

public class FindTheDuplicateNumber {

	public int findTheDuplicateNumber(int[] nums) {
		int n = nums.length;
		Arrays.sort(nums);
		for (int i = 0; i < n - 1; i++) {
			if (nums[i] == nums[i + 1]) {
				return nums[i];
			}
		}
		return 0;
	}

	public static void main(String args[]) {
		Scanner scanner = new Scanner(System.in);
		int n = scanner.nextInt();
		int nums[] = new int[n + 1];
		for (int i = 0; i < nums.length; i++) {
			nums[i] = scanner.nextInt();
		}
		scanner.close();
		int result = new FindTheDuplicateNumber().findTheDuplicateNumber(nums);
		System.out.println(result);
	}
}

/*
Problem Description
Given an array num containing n + 1 integers, where each integer is between 1 and n (inclusive), hence at least one duplicate number must exist. Assume that there is only one duplicate number, find the duplicate one.

Input format
First-line will contain an integer n.

Next line will contain n+1 space-separated integers.

Output format
Print the duplicate number found in the list.

Sample Input 1
5

2 4 5 3 1 5

Sample Output 1
5

Explanation 1
5 is the duplicate in the array

Sample Input 2
7

3 6 1 5 7 4 2 5

Sample Output 2
5

Explanation 2
5 is the duplicate in the array

Constraints
0<= n <=1000000
*/