package mediumLeetcode;

import java.util.ArrayList;
import java.util.List;

public class combine77 {
	public static void main(String[] args) {

	}

	public static List<List<Integer>> ans = new ArrayList<List<Integer>>();
	
	public static List<List<Integer>> combine(int n, int k) {
		backtracking(n, k, new ArrayList<Integer>());
		return ans;
	}
	
	public static void backtracking (int start, int end, List<Integer> integers) {
		for(int i = start; i < end; i++) {
			
		}
	}
}
