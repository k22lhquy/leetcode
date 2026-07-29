package easyLeetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class B136 {
	public static void main(String[] args) {

	}

	public int singleNumber(int[] nums) {
		if(nums.length == 1) {
			return nums[0];
		}
		List<Integer> integers = new ArrayList<Integer>();
		integers.add(nums[0]);
		for(int i = 1; i < nums.length; i++) {
			if(integers.contains(nums[i])) {
				int k = i;
				integers.removeIf(n -> n == nums[k]);
			}else {
				integers.add(nums[i]);
			}
		}
		return integers.get(0);
	}
}
