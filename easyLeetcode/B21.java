package easyLeetcode;

public class B21 {
	public static void main(String[] args) {

	}

	public class ListNode {
		int val;
		ListNode next;

		ListNode() {
		}

		ListNode(int val) {
			this.val = val;
		}

		ListNode(int val, ListNode next) {
			this.val = val;
			this.next = next;
		}
	}

	public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
		ListNode dummy = new ListNode();
		ListNode curry = dummy;
		while (list1 != null && list2 != null) {
			if (list1.val > list2.val) {
				curry.next = list2;
				list2 = list2.next;
			} else {
				curry = list1;
				list1.next = list1.next;
			}
			curry = curry.next;
		}
		if(list1 == null) {
			curry.next = list2;
		}else {
			curry.next = list1;
		}
		return dummy.next;
		
	}
}
