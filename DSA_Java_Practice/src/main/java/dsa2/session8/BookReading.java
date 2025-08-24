package dsa2.session8;

import java.util.*;

class BookReading{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int h = sc.nextInt();
        int a[] = new int[n];

        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();
        int result = bookReading(n,h,a);
        System.out.println(result);
    }

    static int bookReading(int n,int h,int a[]){
         // Binary search for the minimum k
        int low = 1;
        int high = Arrays.stream(a).max().getAsInt(); // Max value in the array is the upper bound

        while (low <= high) {
            int mid = low + (high - low) / 2;
            
            // Check if it's possible to read all books within h hours at speed mid
            if (canReadAllBooksInHours(mid, n, h, a)) {
                high = mid - 1; // Try for a smaller k
            } else {
                low = mid + 1; // Try for a larger k
            }
        }
        
        return low;  // low is the minimum speed k that works
    }

    // Helper function to check if we can read all books within h hours at speed k
    static boolean canReadAllBooksInHours(int k, int n, int h, int[] a) {
        int totalHours = 0;
        
        for (int i = 0; i < n; i++) {
            totalHours += (a[i] + k - 1) / k; // Equivalent to ceil(a[i] / k)
            if (totalHours > h) {
                return false; // If we exceed h hours, return false
            }
        }
        
        return totalHours <= h; // If total hours is within the limit
    }
}

/*
Problem Description
Ujjwal loves to read story books. There are n piles of books, the ith pile has a[i] books. His mom has gone to market and will come back in h hours.

Ujjwal can decide his books-per-hour reading speed of k. Each hour, he chooses some pile of books and reads k books from that pile. If the pile has less than k books, he reads all of them instead and will not read any more books during this hour.

Ujjwal likes to read slowly but still wants to finish reading all the books before his mom returns.

Return the minimum integer k such that he can read all the books within h hours.

Input format
First line contains n and h.

Second line contains n space integers given by a[i].

Output format
A single integer k.

Sample Input 1
4 8

3 6 7 11

Sample Output 1
4

Explanation
The minimum books-per-hour reading speed is 4 such that ujjwal can read all the books within h hours.

Constraints
1 <= n <= 10^4

n <= h <= 10^9

1 <= a[i] <= 10^9
*/