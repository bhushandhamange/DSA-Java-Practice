package dsa1.session9;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeleteNodeInALinkedListDebug {

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		List<Integer> nums = new ArrayList<Integer>();
		for (int i = 0; i < n; i++) {
			nums.add(sc.nextInt());
		}
		int k = sc.nextInt();
		ListNode head = ListNode.createList(nums);
		head = deleteNodeInALinkedList(head, k);
		List<Integer> result = ListNode.extractList(head);
		for (int i = 0; i < result.size(); i++) {
			System.out.print(result.get(i) + " ");
		}
	}

	static ListNode deleteNodeInALinkedList(ListNode head, int k) {

		if (head.val == k) {
			head = head.next;
			return head;
		}

		ListNode temp = head;
		ListNode prev = null;
		while (temp != null) {
			if (temp.val == k) {
				prev.next = temp.next;
				break;
			}
			prev = temp;
			temp = temp.next;

		}
		return head;
	}
}

/*
 * Problem Description Write a function to delete a node (except the tail) in a
 * singly linked list, given only value of that node.
 * 
 * NOTE :All Nodes have unique values.
 * 
 * Input format The Head Node.
 * 
 * Output format Return the linked list after removing that node from the list.
 * 
 * Sample Input 1 4 4 5 1 9 1
 * 
 * Sample Output 1 4 5 9
 * 
 * Explanation You are given the third node with value 1, the linked list should
 * become 4 -> 5 -> 9 after calling your function.
 * 
 * Constraints 1 <= N <= 100000 0 <= A[i] <= 10^9
 */