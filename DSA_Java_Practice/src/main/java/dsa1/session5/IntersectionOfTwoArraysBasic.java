package dsa1.session5;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class IntersectionOfTwoArraysBasic {

	public static void main(String args[]) throws IOException {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		List<Integer> a = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			a.add(sc.nextInt());
		}
		int m = sc.nextInt();
		List<Integer> b = new ArrayList<>();
		for (int i = 0; i < m; i++) {
			b.add(sc.nextInt());
		}
		List<Integer> result = intersectionOfTwoArraysBasic(n, a, m, b);
		BufferedWriter output = new BufferedWriter(new OutputStreamWriter(System.out));
		for (Integer x : result) {
			output.write(x + " ");
		}
		output.flush();
	}

	static List<Integer> intersectionOfTwoArraysBasic(int n, List<Integer> a, int m, List<Integer> b) {

		List<Integer> c = new ArrayList<>();
		Map<Integer, Integer> map = new HashMap<>();

		for (Integer a1 : a) {
			int freq = map.getOrDefault(a1, 0);
			map.put(a1, freq + 1);
		}

		for (Integer b1 : b) {
			int freq = map.getOrDefault(b1, 0);
			if (freq > 0) {
				c.add(b1);
				map.put(b1, freq - 1);
			}
		}

		Collections.sort(c);
		return c;
	}
}

/*
 * Problem Description Given two arrays A and B, write a function to compute
 * their intersection.
 * 
 * Note: Each element in the result should appear as many times as it shows in
 * both arrays. The result needs to be in sorted order.
 * 
 * Input format
 * 
 * First line contains one integer N denoting the number of elements in array A
 * 
 * Next line contains N integers denoting the elements of array A
 * 
 * Next line contains one integer M denoting the number of elements in array B
 * 
 * Next line contains M integers denoting the elements of array B
 * 
 * Output format Single line containing the intersection elements of the two
 * arrays in sorted order.
 * 
 * Sample Input 1
 * 
 * 4
 * 
 * 1 2 2 1
 * 
 * 2
 * 
 * 2 2
 * 
 * Sample Output 1 2 2
 * 
 * Explanation Since 2 2 are the only elements present in both the arrays.
 * 
 * Constraints
 * 
 * 1<=N,M<=10^5
 * 
 * -10^9<=Ai,Bi<=10^9
 */
