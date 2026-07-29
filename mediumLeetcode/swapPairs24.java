package mediumLeetcode;

import mediumLeetcode.libary.ListNode;

public class swapPairs24 {
	public static void main(String[] args) {
		libary.print(swapPairs(libary.test()));
	}

	public static ListNode swapPairs(ListNode head) {

	    ListNode dummyOld = new ListNode();
	    ListNode old = dummyOld;

	    ListNode dummyEven = new ListNode();
	    ListNode even = dummyEven;

	    int count = 0;

	    // tách list
	    while (head != null) {

	        if (count % 2 == 0) {
	            old.next = head;
	            old = old.next;
	        } else {
	            even.next = head;
	            even = even.next;
	        }

	        head = head.next;
	        count++;
	    }

	    // cắt đuôi tránh cycle
	    old.next = null;
	    even.next = null;

	    // merge lại
	    ListNode result = new ListNode();
	    ListNode cur = result;

	    ListNode p1 = dummyOld.next;
	    ListNode p2 = dummyEven.next;

	    while (p1 != null || p2 != null) {

	        if (p2 != null) {
	            cur.next = p2;
	            p2 = p2.next;
	            cur = cur.next;
	        }

	        if (p1 != null) {
	            cur.next = p1;
	            p1 = p1.next;
	            cur = cur.next;
	        }
	    }

	    cur.next = null;

	    return result.next;
	}
}
