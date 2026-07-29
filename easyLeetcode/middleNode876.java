package easyLeetcode;

import easyLeetcode.Libary.ListNode;

public class middleNode876 {
	public static void main(String[] args) {

	}

	public ListNode middleNode(ListNode head) {
		ListNode result = head;
		int count = 0;
		while(head != null) {
			head = head.next;
			count++;
		}
		for(int i = 0; i < count/2; i++) {
			result = result.next;
		}
		return result;
	}
}
