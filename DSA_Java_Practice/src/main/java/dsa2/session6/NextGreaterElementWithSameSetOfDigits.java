package dsa2.session6;

import java.util.*;


class NextGreaterElementWithSameSetOfDigits{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n;
        n=sc.nextInt();
        System.out.print(nextGreaterElementWithSameSetOfDigits(n));
    }

    static int nextGreaterElementWithSameSetOfDigits(int n) {
        // Convert the number to a character array for manipulation
        char[] digits = Integer.toString(n).toCharArray();
        int length = digits.length;
        
        // Step 1: Find the first decreasing element from the right
        int i = length - 2;
        while (i >= 0 && digits[i] >= digits[i + 1]) {
            i--;
        }
        
        // If no such element is found, return -1
        if (i == -1) {
            return -1;
        }
        
        // Step 2: Find the smallest digit greater than digits[i] to the right
        int j = length - 1;
        while (digits[j] <= digits[i]) {
            j--;
        }
        
        // Step 3: Swap digits[i] and digits[j]
        swap(digits, i, j);
        
        // Step 4: Reverse the digits to the right of i
        reverse(digits, i + 1, length - 1);
        
        // Convert back to integer and handle overflow
        try {
            return Integer.parseInt(new String(digits));
        } catch (NumberFormatException e) {
            return -1; // Return -1 if the result exceeds 32-bit integer range
        }
    }
    
    // Helper method to swap two elements in the array
    private static void swap(char[] digits, int i, int j) {
        char temp = digits[i];
        digits[i] = digits[j];
        digits[j] = temp;
    }
    
    // Helper method to reverse a portion of the array
    private static void reverse(char[] digits, int start, int end) {
        while (start < end) {
            swap(digits, start, end);
            start++;
            end--;
        }
    }
}

/*
 * Problem Description
Given a positive integer n, find the smallest integer which has exactly the same digits existing in the integer n and is greater in value than n. If no such positive integer exists, return -1.

Input format
A 32 bit integer N

Output format
A single integer

Sample Input 1
12

Sample Output 1
21

Explanation
There is only one number greater than 12 which is composed of 2 and 1 and it is 21.

Constraints
0<= N <= 10^9
 */
