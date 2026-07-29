package easyLeetcode;

import java.util.Arrays;

public class moveZeroes283 {
	public static void main(String[] args) {
		int [] arr = {0,1,0,3,12};
		moveZeroes(arr);
		for (int i : arr) {
			System.out.println(i);
		}
	}

	public static void moveZeroes(int[] nums) {
		int left = 0;
		int right = 0;
		while(right < nums.length) {
			if(nums[right] != 0) {
				swap(left, right, nums);
				left++;
				right++;
			}else {
				right ++;
			}
		}
		
	}
	
	public static void swap(int a, int b, int []nums) {
		int temp = nums[a];
		nums[a] = nums[b];
		nums[b] = temp;
	}
}
