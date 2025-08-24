package dsa2.session10;

import java.util.*;

class ReverseBits{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        long t = sc.nextLong();

        while(t-->0){
            long n = sc.nextLong();
            long ans = reverseBits(n);
            System.out.println(ans);
        }
    }

    static long reverseBits(long n){
        long reversed = 0;
        for (int i = 0; i < 32; i++) { // Loop through 32 bits
            // Extract the least significant bit of n
            long bit = n & 1;
            // Shift reversed to the left and add the extracted bit
            reversed = (reversed << 1) | bit;
            // Right shift n to process the next bit
            n >>= 1;
        }
        return reversed;
    }
}

/*
Problem Description
Reverse the bits of a given 32 bits unsigned integer.

Hint: To avoid negative values caused by integer overflow, utilize BigInt in your JavaScript code for handling large integer computations.BigInt is a JavaScript built-in object used to represent integers larger than the range supported by the Number primitive.

Input format
First line contains the number of test cases.

Each line contains a 32 bit unsigned integer.

Output format
Output the Reversed unsigned integer.

Sample Input 1
1

43261596

Sample Output 1
964176192

Explanation 1
The input binary string 00000010100101000001111010011100 represents the unsigned integer 43261596, so return 964176192 whose binary representation is 00111001011110000010100101000000

Constraints
1 <= T <= 10^5

0 <= N <= 2^32-1
*/