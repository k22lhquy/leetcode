package easyLeetcode;

import java.util.ArrayList;
import java.util.List;

import easyLeetcode.Libary.TreeNode;

public class binaryTreePaths257 {
	public static void main(String[] args) {
		
	}

	public List<String> binaryTreePaths(TreeNode root) {

        List<String> result = new ArrayList<>();

        dfs(root, "", result);

        return result;
    }

    public void dfs(TreeNode root, String path, List<String> result) {

        if (root == null) {
            return;
        }

        path += root.val;

        // leaf node
        if (root.left == null && root.right == null) {

            result.add(path);

            return;
        }

        path += "->";

        dfs(root.left, path, result);

        dfs(root.right, path, result);
    }
}
