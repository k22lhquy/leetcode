package mediumLeetcode;

import mediumLeetcode.libary.ListNode;

public class removeNthFromEnd19 {
	public static void main(String[] args) {
//		libary.print(libary.test());
		System.out.println(removeNthFromEnd(libary.test(), 2));
	}

	public static ListNode removeNthFromEnd(ListNode head, int n) {
		ListNode backUpHead = head;
		ListNode result = new ListNode();
		ListNode cur = result;
		int count = 0;
		while(backUpHead != null) {
			backUpHead = backUpHead.next;
			count ++;
		}
		count = count - n;
		while(count > 0) {
			cur.next = head;
			head = head.next;
			cur = cur.next;
			count--;
		}
		cur.next = head.next;
//		libary.print(result.next);
		
		return result.next;
	}
}
