package dsa1.session7;

import java.util.ArrayList;
import java.util.List;

//Use new ListNode(data) to create new node

public class LinkedListSplit {

	public List<ListNode> linkedListSplit(ListNode head) {
		ListNode curr = head;
		ListNode oddHead = null;
		ListNode oddTail = null;
		ListNode evenHead = null;
		ListNode evenTail = null;

		while (curr != null) {

			if (curr.val % 2 == 1) {
				if (oddHead == null) {
					oddHead = curr;
					oddTail = curr;
				} else {
					oddTail.next = curr;
					oddTail = oddTail.next;
				}
			} else {
				if (evenHead == null) {
					evenHead = curr;
					evenTail = curr;
				} else {
					evenTail.next = curr;
					evenTail = evenTail.next;
				}
			}

			curr = curr.next;
		}

		if (oddTail != null)
			oddTail.next = null;
		if (evenTail != null)
			evenTail.next = null;

		List<ListNode> res = new ArrayList<>();
		res.add(oddHead);
		res.add(evenHead);

		return res;
	}
}

/*
 * Problem Description Given a linked list, split it into two lists such that
 * all the nodes with even data are in one list and the ones with odd data are
 * in another list.
 * 
 * 
 * Make sure that the nodes appear in the same order in which they are present
 * in the original list. For instance, for 1, 2, 3, 4, 5, odd data nodes have to
 * be 1, 3, 5 and not 1, 5, 3 for the tests to pass.
 * 
 * 
 * Note that input and output are being handled by a main() method behind the
 * scenes, so you do NOT have to implement the main() method or any I/O here.
 * 
 * 
 * You’d have to implement the function defined in the stub, and return the
 * answer based on the return type of the function.
 * 
 * 
 * The structure of the linked list is given as a reference for you while
 * writing the code. Do not make any modifications to it, or any of the rest of
 * the stub, or the tests would fail.
 * 
 * 
 * Input format There are two lines of input.
 * 
 * First line contains the N size of the linked list.
 * 
 * Next line contains N space separated integers describing the linked list.
 * 
 * Output format Print the list with odd elements in the first line and the list
 * with even elements in the second line.
 * 
 * Sample Input 1 5
 * 
 * 1 3 2 4 5
 * 
 * Sample Output 1 1 3 5
 * 
 * 2 4
 * 
 * Constraints 1 <= N <= 200
 */
