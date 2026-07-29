package easyLeetcode;

import java.util.ArrayList;
import java.util.List;

public class findDisappearedNumbers448 {
	public static void main(String[] args) {

	}

	public static List<Integer> findDisappearedNumbers(int[] nums) {
		int []arr = new int [nums.length + 1];
		List<Integer> result = new ArrayList<Integer>();
		for(int i = 0; i < nums.length; i++) {
			arr[nums[i]] = 1;
		}
		for(int i = 1;  i <= nums.length; i++) {
			if(arr[i] == 0) {
				result.add(i);
			}
		}
		return result;
	}
}
