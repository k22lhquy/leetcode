package easyLeetcode;

public class NumArray {
	int nums[];

	public NumArray(int[] nums) {
        this.nums = nums;
    }

	public int sumRange(int left, int right) {
		int sum = 0;
		for(int i = left; i <= right; i++) {
			sum += nums[i];
		}
		return sum;
	}
	
	public static void main(String[] args) {
		int [] a = {-2, 0, 3, -5, 2, -1};
		NumArray array = new NumArray(a);
	}
}
