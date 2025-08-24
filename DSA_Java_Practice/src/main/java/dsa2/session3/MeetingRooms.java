package dsa2.session3;

import java.util.Arrays;
import java.util.Scanner;

public class MeetingRooms {

	public int findNumRooms(int[][] meetings) {
		int n = meetings.length;
		if (n == 0) {
			return 0;
		}

		int[] startTimes = new int[n];
		int[] endTimes = new int[n];

		// Populate startTimes and endTimes arrays
		for (int i = 0; i < n; i++) {
			startTimes[i] = meetings[i][0];
			endTimes[i] = meetings[i][1];
		}

		// Sort startTimes and endTimes arrays
		Arrays.sort(startTimes);
		Arrays.sort(endTimes);

		int startPtr = 0;
		int endPtr = 0;
		int roomsRequired = 0;
		int maxRooms = 0;

		// Use two pointers to determine overlap
		while (startPtr < n && endPtr < n) {
			if (startTimes[startPtr] < endTimes[endPtr]) {
				// Meeting starts before the previous meeting ends (overlap)
				roomsRequired++;
				startPtr++;
			} else {
				// Meeting ends before or at the same time as the previous meeting ends
				roomsRequired--;
				endPtr++;
			}
			// Update maxRooms as needed
			maxRooms = Math.max(maxRooms, roomsRequired);
		}

		return maxRooms;
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		int n = scanner.nextInt();

		int[][] nums = new int[n][2];

		for (int i = 0; i < n; i++) {
			nums[i][0] = scanner.nextInt();
			nums[i][1] = scanner.nextInt();
		}

		int result = new MeetingRooms().findNumRooms(nums);

		System.out.printf("%d", result);
	}
}

/*
 * Problem Description Given a list of meeting time intervals, you have to find
 * the minimum number of rooms required to organize all the meetings.
 * 
 * Input format First line contains an integer N, indicating the number of
 * meetings.
 * 
 * Next N lines contain two space separated integers S and E, indicating the
 * Starting and Ending time of a meeting, respectively.
 * 
 * Output format Print the minimum number of rooms required.
 * 
 * Constraints N <= 100000
 * 
 * 0 <= S,E <= 1000000000 (10^9)
 * 
 * Si < Ei
 * 
 * Sample Input 1 3
 * 
 * 0 20
 * 
 * 5 10
 * 
 * 10 15
 * 
 * Sample Output 1 2
 * 
 * Explanation 1 One room can host the 1st meeting (0-20) and the other room can
 * host both the 2nd meeting (5-10) and 3rd meeting (10-15), one after the
 * other.
 * 
 * So, only 2 rooms are required if total for the 3 meetings.
 */