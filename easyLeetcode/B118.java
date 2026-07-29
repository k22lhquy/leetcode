package easyLeetcode;

import java.util.ArrayList;
import java.util.List;

public class B118 {
	public static void main(String[] args) {
		generate(5);
	}

	public static List<List<Integer>> generate(int numRows) {
		int [][] arr = new int [numRows][numRows];
		List<List<Integer>> result = new ArrayList<List<Integer>>();
		for(int i = 0; i < numRows; i++) {
			for(int j = 0; j <= i; j++) {
				if(j == 0 || i == j) {
					arr[i][j] = 1;
				}else {
					arr[i][j] = 0;
				}
			}
		}
		for(int i = 2; i < numRows; i++) {
			for(int j = 1; j <= i; j++ ) {
				arr[i][j] = arr[i-1][j-1] + arr[i-1][j];
			}
		}
		for(int i = 0; i < numRows; i++) {
			List<Integer> a = new ArrayList<Integer>();
			for(int j = 0; j <= i; j++) {
				a.add(arr[i][j]);
			}
			result.add(a);
		}
		return result;
		
	}
}
