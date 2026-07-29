package mediumLeetcode;

import java.util.ArrayList;
import java.util.List;

import mediumLeetcode.libary.TreeNode;

public class GetAllElements {
	public static void main(String[] args) {
		libary.printTree(libary.testTree());
//		libary.testTree();
	}

	public static List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
		List<Integer> integers = new ArrayList<Integer>();
		if(root1 != null) {
			addList(root1, integers);
		}
		if(root2 != null) {
			addList(root2, integers);
		}
		integers.sort((o1, o2) -> o1 - o2);
		return integers;
	}
	
	public static void addList(TreeNode root, List<Integer> integers) {
		integers.add(root.val);
		if(root.left != null) {
			addList(root.left, integers);
		}
		if(root.right != null) {
			addList(root.right, integers);
		}
	}
}
