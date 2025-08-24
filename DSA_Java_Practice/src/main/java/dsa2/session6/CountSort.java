package dsa2.session6;

import java.util.*;

class CountSort {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String s = sc.next();

        String res = countSort(n, s);

        System.out.println(res);

    }

    static String countSort(int n, String s) {
        Map<Character, Integer> map = new HashMap<>();

        for (int i = 0 ; i < n; i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }

        StringBuilder sb = new StringBuilder();

        char[] arr = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j',
        'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v','w', 'x', 'y', 'z'};
        
        for (char c : arr) {
            if (map.getOrDefault(c, 0) != 0 ) {
                for (int i= 1; i <= map.get(c); i++)
                    sb.append(c);
            }
        } 

        return sb.toString();
    }
}

/*
 * Problem Description
A string S is given consisting of lowercase alphabetical characters only. You need to return a sorted string using Count Sort.

Input format
First line will contain a single integer n representing size of the given string.

Second line will contain a single string S of size n.

Output format
Output the string in a single line.

Sample Input 1
10

abcdeedcba

Sample Output 1
aabbccddee

Constraints
1<=n<=10^6

String S will contain lowercase alphabetical characters only
 */
