package mediumLeetcode;

import mediumLeetcode.libary.ListNode;

public class libary {
	public static class ListNode {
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

	public static class TreeNode {
		int val;
		TreeNode left;
		TreeNode right;

		TreeNode() {
		}

		TreeNode(int val) {
			this.val = val;
		}

		TreeNode(int val, TreeNode left, TreeNode right) {
			this.val = val;
			this.left = left;
			this.right = right;
		}
	}
	
	public static ListNode test() {
		ListNode head = new ListNode();
		ListNode cur = head;
		for(int i = 1; i < 6; i++) {
			cur.next = new ListNode(i);
			cur = cur.next;
		}
		
		return head.next;
	}
	
	public static ListNode testArr(int []arr) {
		ListNode head = new ListNode();
		ListNode cur = head;
		for(int i = 0; i < arr.length; i++) {
			cur.next = new ListNode(arr[i]);
			cur = cur.next;
		}
		
		return head.next;
	}
	
	public static TreeNode testTree() {
		TreeNode head = new TreeNode();
		TreeNode cur = head;
		cur.val = 1;
		cur.left = new TreeNode(2);
		cur.right = new TreeNode(3);
		return head;
	}
	
//	public static void printTree() {
//		
//	}
	
	public static void printTree(TreeNode treeNode) {
		System.out.println(treeNode.val);
		if(treeNode.left != null) {
			printTree(treeNode.left);
		}
		if(treeNode.right != null) {
			printTree(treeNode.right);
		}
	}
	
	public static void print(ListNode head) {
		while(head != null) {
			System.out.print(head.val + "   ");
			head = head.next;
		}
	}
}
