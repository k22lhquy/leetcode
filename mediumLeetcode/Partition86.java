package mediumLeetcode;

import mediumLeetcode.libary.ListNode;

public class Partition86 {
	public static void main(String[] args) {
		int [] arr = {4,3,5};
		ListNode root = libary.testArr(arr);
		libary.print(partition(root, 3));
	}

	public static ListNode partition(ListNode head, int x) {
		ListNode dummy = new ListNode();
		ListNode cur = dummy;
		ListNode greater = new ListNode();
		ListNode saveGreater = greater;
		while(head != null) {
			if(head.val < x) {
				cur.next = new ListNode(head.val);
				cur = cur.next;
			}else {
				greater.next = new ListNode(head.val);
				greater = greater.next;
			}
			head = head.next;
		}
		cur.next = saveGreater.next;
		return dummy.next;
	}
}
