package dsa2.session8;

import java.util.*;

class NthRoot {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {

            int x = sc.nextInt();
            int n = sc.nextInt();

            int ans = nthRoot(x, n);

            System.out.println(ans);
        }
    }

    static int nthRoot(int x, int n) {
        // Special case: if x is 1, the nth root is always 1 regardless of n.
        if (x == 1) return 1;
        
        // Binary search range
        int low = 1, high = x;
        int result = 0;
        
        while (low <= high) {
            int mid = low + (high - low) / 2;
            long power = 1;
            
            // Calculate mid^n using a loop to avoid overflow
            for (int i = 0; i < n; i++) {
                power *= mid;
                if (power > x) break;  // No need to compute further if it exceeds x
            }

            if (power == x) {
                return mid;  // Found exact root
            } else if (power < x) {
                low = mid + 1;
                result = mid;  // Store the best candidate
            } else {
                high = mid - 1;
            }
        }

        return result;  // Return the floor of the nth root
    }

}

/*
Problem Description
You are given a X positive integer. You need to find the N-th root of X.

If the N-th root is in decimal you need to print its floor value e.g, floor(3.23) = 3.

Input format
First line contains T i.e, the number of test cases.

Each test case has a single line that contains two positive integers, X and N.

Output format
For each test case print the floor(N-th root of X) in a new line.

Sample Input 1
4

4 2

9 3

11 2

16 4

Sample Output 1
2

2

3

2

Explanation
For X = 4 and N = 2 => (4) ^ (1/2) = 2. And floor(2) = 2

For X = 9 and N = 3 => (9) ^ (1/3) = 2.08. And floor(2.08) = 2

For X = 11 and N = 2 => (11) ^ (1/2) = 3.316. And floor(3.316) = 3

For X = 16 and N = 4 => (16) ^ (1/4) = 2. And floor(2) = 2

Constraints
1 <= T <= 10 ^ 4

1 <= X <= 10 ^ 9

1 <= N <= 10 ^ 8
*/