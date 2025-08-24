package intv1.session4;

import java.util.HashSet;
import java.util.Scanner;

public class CommonArray {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		int n = scan.nextInt();
		int[] a = new int[n];

		for (int i = 0; i < n; i++) {
			a[i] = scan.nextInt();
		}

		int m = scan.nextInt();
		int[] b = new int[m];

		for (int i = 0; i < m; i++) {
			b[i] = scan.nextInt();
		}

		HashSet<Integer> setCommon = getCommonElements(a, b);

		if (setCommon.isEmpty()) {
			System.out.println(-1);
		} else {
			for (Integer e : setCommon) {
				System.out.print(e + " ");
			}
		}
	}

	public static HashSet<Integer> getCommonElements(int[] a, int[] b) {
		HashSet<Integer> setA = new HashSet<>();
		HashSet<Integer> commonElements = new HashSet<>();

		for (int e : a) {
			setA.add(e);
		}

		for (int e : b) {
			if (setA.contains(e)) {
				commonElements.add(e);
			}
		}
		return commonElements;
	}
}

/*
 * Problem Description Given two arrays 'a' and 'b', print the common elements
 * between two arrays of integers. Numbers within an array will not repeat. If
 * there are no common elements between the two arrays print -1.
 * 
 * Input format First line contains an integer 'n', the size of array 'a'.
 * 
 * Second line contains 'n' integers , the elements of the array 'a'.
 * 
 * Third line contains an integer 'm', the size of array 'b'.
 * 
 * Fourth line contains 'm' integers , the elements of the array 'b'.
 * 
 * Output format Output all the common elements between two arrays separated by
 * space. If there are no common elements between the two arrays output -1.
 * 
 * Sample Input 1 6
 * 
 * 1 2 3 4 5 6
 * 
 * 5
 * 
 * 5 2 6 8 9
 * 
 * Sample Output 1 2 5 6
 * 
 * Explanation The numbers 2, 5 and 6 are the common elements between two
 * arrays.
 * 
 * Constraints 1 <= n,m <= 100
 * 
 * 1 <= a[i],b[i] <= 1000
 */