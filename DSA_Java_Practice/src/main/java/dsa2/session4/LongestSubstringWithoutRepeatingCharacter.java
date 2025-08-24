package dsa2.session4;

import java.util.*;

class LongestSubstringWithoutRepeatingCharacter {
    public int lengthOfLongestSubstring(String s) {
        int longestSubstringLength = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        for (int left = 0 ; left < s.length(); left++) {
            int count = 0;
            char c = s.charAt(left);
            map.put(c, 1);
            count ++;
            for (int right = left + 1; right < s.length(); right++) {
                char d = s.charAt(right);
                if (map.containsKey(d)) {
                    break;
                } else {
                    map.put(d,1);
                    count ++;
                }
            }
            map.clear();
            longestSubstringLength = Math.max(longestSubstringLength, count);
        }

        return longestSubstringLength;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s = in.nextLine();
        int result = new LongestSubstringWithoutRepeatingCharacter().lengthOfLongestSubstring(s);
        System.out.println(result);
    }
}

/*
 * Problem Description
Given a string, find the length of the longest substring which has no repeating characters.

Input format
Input is a string.

Output format
Output is an integer representing the longest substring with no repeating characters.

Sample Input 1
aabcccbcb

Sample Output 1
3

Explanation 1
"abc" is the longest substring with no repeating characters.

Sample Input 2
cdddddd

Sample Output 2
2

Explanation 2
"cd" is the longest substring with no repeating characters.
 */
