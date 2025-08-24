package dsa2.session4;

import java.util.*;

//Implement your solution here
class LongestSubstringWithAtMostKDistinctCharacter {

 public int lengthOfLongestSubstringKDistinct(String s, int k) {
     if (s == null || s.length() == 0 || k == 0) {
         return 0;
     }

     HashMap<Character, Integer> map = new HashMap<>();
     int maxLength = 0;
     int left = 0;

     for (int right = 0; right < s.length(); right++) {
         char currentChar = s.charAt(right);
         map.put(currentChar, map.getOrDefault(currentChar, 0) + 1);

         while (map.size() > k) {
             char leftChar = s.charAt(left);
             map.put(leftChar, map.get(leftChar) - 1);
             if (map.get(leftChar) == 0) {
                 map.remove(leftChar);
             }
             left++;
         }

         maxLength = Math.max(maxLength, right - left + 1);
     }

     return maxLength;
 }
 public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
     int n = scanner.nextInt();
     int k = scanner.nextInt();
	    scanner.nextLine();
     String s = scanner.nextLine();
     scanner.close();

     int result = new LongestSubstringWithAtMostKDistinctCharacter().lengthOfLongestSubstringKDistinct(s,k);
     System.out.println(result);
 }
}

/*
 * Problem Description
Given a string, find the length of the longest substring that contains at most K distinct characters.

Note:

Uppercase and Lowercase characters should be considered as different characters.

There can be numbers and special characters as well.

Input format
There are 2 lines of input.

First-line contains two space-separated integers representing the value of N and K.

The next line contains the string S of length N.

Output format
The length of the longest substring T that contains at most K distinct characters.

Constraints
1 <= N <= 10^5

0 <= K <= 256

Sample Input 1
5 3

abacd

Sample Output 1
4

Explanation 1
The longest substring that has 3 distinct characters, "abac", is of length 4.

Sample Input 2
6 3

Xyyzya

Sample Output 2
5

Explanation
There are 2 substrings, "Xyyzy" and “yyzya” which are the longest ones having 3 distinct characters and their length is 5.
 */
