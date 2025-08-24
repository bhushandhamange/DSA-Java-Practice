package dsa2.session10;

import java.util.*;

class TwoNonRepeatingNumbers{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for(int i=0;i<n;i++){
            nums[i] = sc.nextInt();
        }
        int ans[] = twoNonRepeatingNumbers(nums);
        System.out.println(ans[0]+" "+ans[1]);
        sc.close();
    }

    static int[] twoNonRepeatingNumbers(int[] nums) {
        // Step 1: XOR all numbers to get the XOR of the two unique numbers
        int xor = 0;
        for (int num : nums) {
            xor ^= num;
        }

        // Step 2: Find the rightmost set bit in the XOR
        int diffBit = xor & -xor;

        // Step 3: Divide the numbers into two groups and XOR them separately
        int num1 = 0, num2 = 0;
        for (int num : nums) {
            if ((num & diffBit) == 0) {
                num1 ^= num;
            } else {
                num2 ^= num;
            }
        }

        // Step 4: Return the two numbers in sorted order
        if (num1 > num2) {
            return new int[]{num2, num1};
        } else {
            return new int[]{num1, num2};
        }
    }
}

/*
Problem Description
Given an array in which all numbers except two are repeated once. (i.e. we have 2k+2 numbers and k numbers are occurring twice and remaining two have occurred once).

Find those two numbers in the most efficient way. Return the two numbers in a sorted manner.

Input format
First line of input contains N which denotes the number of elements in the input array.

The next line of input contains N space separated integers.

Output format
Return the two numbers which are present only once in the array in a sorted manner(i.e smaller number first).

Sample Input 1
8

2 3 7 9 11 2 3 11

Sample Output 1
7 9

Explanation
All numbers except 7 and 9 are repeated once.

Constraints
2<=N<=100000

1<=arr[i]<=100000
*/