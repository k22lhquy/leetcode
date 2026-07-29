package mediumLeetcode;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import mediumLeetcode.libary.TreeNode;

public class createBinaryTree2196 {
	public static void main(String[] args) {
		int [][] arr = {{20,15,1},{20,17,0},{50,20,1},{50,80,0},{80,19,1}};
		
	}

	public TreeNode createBinaryTree(int[][] descriptions) {

	    Map<Integer, TreeNode> map = new HashMap<>();
	    Set<Integer> children = new HashSet<>();

	    for (int[] d : descriptions) {

	        int parent = d[0];
	        int child = d[1];
	        int isLeft = d[2];

	        TreeNode parentNode =
	                map.computeIfAbsent(parent, k -> new TreeNode(k));

	        TreeNode childNode =
	                map.computeIfAbsent(child, k -> new TreeNode(k));

	        if (isLeft == 1) {
	            parentNode.left = childNode;
	        } else {
	            parentNode.right = childNode;
	        }

	        children.add(child);
	    }

	    for (int[] d : descriptions) {
	        int parent = d[0];

	        if (!children.contains(parent)) {
	            return map.get(parent);
	        }
	    }

	    return null;
	}
	
	
}
