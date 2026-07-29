package easyLeetcode;

public class sortedSquares977 {
	public static void main(String[] args) {
		int []arr = {-7,-3,2,3,11};
		for(int x : sortedSquares(arr)) {
			System.out.print(x + " ");
		}
	}

	public static int[] sortedSquares(int[] nums) {
		int []arr = new int [10002];
		int []result = new int [nums.length];
		int k = 0;
		for(int i = 0; i < nums.length; i++) {
			int l = Math.abs(nums[i]);
			arr[l]++;
		}
		for(int i = 0; i < arr.length; i++) {
			for(int j = 0; j < arr[i]; j++) {
				result[k++] = i*i;
			}
		}
		return result;
	}
}
