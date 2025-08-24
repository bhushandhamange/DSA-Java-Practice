package dsa2.session8;

import java.util.*;


class PeakElement{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];

        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.print(peakElement(arr));
    }

    static int peakElement(int arr[]){
        int low = 0, high = arr.length - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            // Check if mid is a peak
            if (arr[mid] > arr[mid + 1]) {
                // Peak is in the left half or at mid
                high = mid;
            } else {
                // Peak is in the right half
                low = mid + 1;
            }
        }

        // low and high will converge to the peak element
        return low;
    }
}

/*
Problem Description
A peak element is an element that is strictly greater than its neighbors. Given an integer array nums, find a peak element, and return its index. If the array contains multiple peaks, return the index to any of the peaks. You may imagine that nums[-1] = nums[n] = -∞. You must write an algorithm that runs in O(log n) time.

Input format
The first line contains an integer N, the size of the input array. The second line contains N integers, the elements of the given array.

Output format
Return a single integer, the index of the peak element in the array (0-based).

Sample Input 1
4

1 2 3 1

Sample Output 1
2

Explanation
3 is a peak element and your function should return the index number 2.

Constraints
1 <= nums.length <= 1000

1 <= nums[i] <= 2^31 - 1

nums[i] != nums[i + 1] for all valid i
*/