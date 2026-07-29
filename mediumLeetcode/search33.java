package mediumLeetcode;

public class search33 {
	public static void main(String[] args) {
		int []nums = {7,8,0,1,2,3,4,5};
		System.out.println(search(nums, 0));
	}

	public static int search(int[] nums, int target) {
		if(target < nums[0] && target > nums[nums.length - 1]) {
			return -1;
		}
		int left = 0;
		int right = nums.length - 1;
		while(right >= left) {
			if(target == nums[left]) {
				return left;
			}else if(target == nums[right]) {
				return right;
			}
			int mid = (right + left)/2;
			if(target == nums[mid]) {
				return mid;
			}else if(target < nums[right]) {
				left = mid + 1;
			}else if(target > nums[left]) {
				right = mid - 1;
			}
		}
		return right;
	}
}
