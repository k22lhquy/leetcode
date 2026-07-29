package easyLeetcode;

public class missingNumber268 {
	public static void main(String[] args) {

	}

	public int missingNumber(int[] nums) {
		int tong = nums.length*(nums.length + 1 ) /2;
		for(int i = 0; i < nums.length; i++) {
			tong -= nums[i];
		}
		return tong;
	}
}
