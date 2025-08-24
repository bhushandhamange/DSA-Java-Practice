package dsa2.session4;

import java.util.Scanner;

class MaximumSubarraySumSizeK {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(maximumSubarraySumSizeK(arr, n, k));
        sc.close();
    }

    static int maximumSubarraySumSizeK(int[] arr, int n, int k) {

        if (n == k) {
            return -1;
        }
        int sum = 0;
        for (int i= 0; i <k; i++) {
            sum = sum + arr[i];
        }
        int max = sum;

        int i = 0;
        for (int left = k; left < n ; left++) {
            
            sum = sum  + arr[left] - arr[i];
                       
            max = Math.max(max, sum);

            i++;
        }
        return max;
    }
}

/*
 * Problem Description
Given an array of integers and a number k, find the maximum sum of a subarray of size k.

Input format
First line of input contains two integers N and K, where N is the size of the array and K is the subarray size.

Second line of input contains N integers denoting the array elements.

Output format
Print the maximum sum of a subarray of size k.

Sample Input 1
4 2

100 200 300 400

Sample Output 1
700

Explanation
We get maximum sum by adding subarray {300,400}

of size 2.

Constraints
1<=K<=N<=100000

0<=abs(arr[i])<=10000
 */
