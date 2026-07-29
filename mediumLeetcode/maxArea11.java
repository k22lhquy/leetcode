package mediumLeetcode;

public class maxArea11 {
	public static void main(String[] args) {
		int []arr = {1,8,6,2,5,4,8,3,7};
		System.out.println(maxArea(arr));
	}
	
	public static int maxArea(int[] height) {
		int left = 0;
		int right = height.length - 1;
		int max = 0;
		int count = 0;
		int longMaxArea = right;
		while(right > left) {
			if(height[right] > height[left]) {
				count = height[left++] * longMaxArea;
			}else {
				count = height[right--] * longMaxArea;
			}
			max = Math.max(max, count);
			longMaxArea--;
		}
		return max;
	}
}
