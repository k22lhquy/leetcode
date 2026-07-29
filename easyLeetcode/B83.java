package easyLeetcode;

public class B83 {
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

	public ListNode deleteDuplicates(ListNode head) {
		if(head == null) {
			return head;
		}
		ListNode dummy = new ListNode();
		ListNode cur = dummy;
		while(head != null) {
			cur.next = new ListNode(head.val);
			int value = head.val;
			head = head.next;
			if(head == null) {
				break;
			}
			while(head.val == value) {
				head = head.next;
				if(head == null) {
					break;
				}
			}
			cur = cur.next;
		}
		
		return dummy.next;
	}
}
