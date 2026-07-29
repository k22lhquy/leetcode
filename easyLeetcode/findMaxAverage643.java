package easyLeetcode;

public class findMaxAverage643 {
	public static void main(String[] args) {
		int [] arr = {1,12,-5,-6,50,3};
		System.out.println(findMaxAverage(arr, 4));
	}

	public static double findMaxAverage(int[] nums, int k) {
		int begin = 0;
		for(int i = 0; i < k; i++) {
			begin += nums[i];
		}
		int maxValueOfK = begin;
		for(int i = k; i < nums.length; i++) {
			begin = begin - nums[i - k] + nums[i];
			maxValueOfK = Math.max(maxValueOfK, begin);
		}
		double result = (double)maxValueOfK / (double)k;
		return result;
	}
}
