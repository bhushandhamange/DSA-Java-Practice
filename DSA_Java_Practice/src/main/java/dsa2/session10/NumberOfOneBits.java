package dsa2.session10;

import java.util.*;


class NumberOfOneBits{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        int ans = numberOfOneBits(n);
        System.out.print(ans);
    }

    static int numberOfOneBits(long n){
        int count = 0;
        while (n > 0) {
            count += (n & 1); // Check if the least significant bit is 1
            n >>= 1;         // Shift bits to the right
        }
        return count;
    }
}

/*
 * Problem Description
Write a function that takes an unsigned integer and return the number of '1' bits it has (also known as the Hamming weight).

Hint: To avoid negative values caused by integer overflow, utilize BigInt in your JavaScript code for handling large integer computations.BigInt is a JavaScript built-in object used to represent integers larger than the range supported by the Number primitive.

Input format
Single line containing one 32-bit unsigned integer N.

Output format
Single line containing number of 1 bits in N.

Sample Input 1
5

Sample Output 1
2

Explanation 1
Binary representation of 5 is:

101

Hence total number of 1 bits = 2

Constraints
0<=N<=2^32-1    
 */
