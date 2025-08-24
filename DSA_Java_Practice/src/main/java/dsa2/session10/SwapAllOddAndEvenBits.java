package dsa2.session10;

import java.io.*;
import java.util.*;

class SwapAllOddAndEvenBits {

    // Complete the function below
    public long swapBits(long n) {
        // Masks for even and odd bits
        long evenMask = 0xAAAAAAAA; // 10101010101010101010101010101010
        long oddMask = 0x55555555;  // 01010101010101010101010101010101

        // Extract even and odd bits
        long evenBits = n & evenMask; // Get even bits
        long oddBits = n & oddMask;  // Get odd bits

        // Shift even bits to the right and odd bits to the left
        evenBits >>= 1;
        oddBits <<= 1;

        // Combine the shifted even and odd bits
        return (evenBits | oddBits);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();
        scanner.close();
        long result = new SwapAllOddAndEvenBits().swapBits(n);
        System.out.println(result);
    }
}

/*
 * Problem Description
Given an unsigned integer N, swap all odd bits with even bits. Every even position bit is swapped with the adjacent bit on the right side and every odd position bit is swapped with adjacent on the left side. Assume a 32 bit integer.

Hint: To avoid negative values caused by integer overflow, utilize BigInt in your JavaScript code for handling large integer computations.BigInt is a JavaScript built-in object used to represent integers larger than the range supported by the Number primitive.

Input format
N which represents an unsigned integer.

Output format
Single output integer after the algorithm has successfully swapped bits of the input.

Constraints
0 <= N <= 2147483647

Sample Input 1
22

Sample Output 1
41

Explanation 1
The given number is 22 (00010110), it should be converted to 41 (00101001).

Sample Input 2
13

Sample Output 2
14

Explanation 2
The given number is 13 (00001101), it should be converted to 14 (00001110).
 */
