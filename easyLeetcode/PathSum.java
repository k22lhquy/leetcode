package easyLeetcode;

public class PathSum {
	public static void main(String[] args) {

	}

	public class TreeNode {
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

	public static boolean hasPathSum(TreeNode root, int targetSum) {

	    if (root == null) {
	        return false;
	    }

	    // leaf node
	    if (root.left == null && root.right == null) {
	        return targetSum == root.val;
	    }

	    return hasPathSum(root.left, targetSum - root.val)
	        || hasPathSum(root.right, targetSum - root.val);
	}
}
