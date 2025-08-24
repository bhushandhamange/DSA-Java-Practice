package dsa2.session4;

import java.util.*;

class LargestSubarraySumZero {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr[] = new int[n];

        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        ArrayList<Integer> res = largestSubarraySumZero(n, arr);

        for (int j : res)
            System.out.print(j + " ");

    }

    static ArrayList<Integer> largestSubarraySumZero(int n, int arr[]) {
        HashMap<Integer, Integer> pref = new HashMap<>();
        pref.put(0, -1);
        int sum = 0;
        int ansLeft = -1 , ansRight = -2;

        for (int right = 0 ; right < n ; right++ ) {
            sum = sum + arr[right];

            if(pref.containsKey(sum)) {
                int left = pref.get(sum) + 1;
                if (right - left + 1 > ansRight - ansLeft + 1) {
                    ansLeft = left;
                    ansRight = right;
                }
            } else {
                pref.put(sum , right);
            }
        }
        ArrayList<Integer> res = new ArrayList<>();

        if (ansLeft != -1) {
            for (int i = ansLeft; i <= ansRight; i++) {
                res.add(arr[i]);
            }
            return res;
        } else {
            res.add(-1);
            return res;
        }
    }
}

/*
 * Problem Description
Given an integer array, find the largest subarray with sum 0 . If there is more than one subarray with the largest length, return the subarray with the lowest starting index.

If there is no such sub-array print -1.

Input format
There are 2 lines of input.

First line contains an integer N.

Next line consists of N integers, the values of the array.

Output format
Print the elements of the sub-array with spaces which have the largest length and sum of elements equal to zero.

Sample Input 1
6

2 3 1 -4 0 6

Sample Output 1
3 1 -4 0

Explanation
The largest subarray with sum zero is (3, 1, -4, 0)

Constraints
1 <= N <= 10^5

-10^4 <= arr[i] <= 10^4
 */
