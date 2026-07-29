package easyLeetcode;

import java.util.Arrays;

public class MinimumCost2144 {
	public static void main(String[] args) {
		int [] arr = {6,5,7,9,2,2};
		System.out.println(minimumCost(arr));
	}

	public static int minimumCost(int[] cost) {
		int length = cost.length - 1;
		int sum = 0;
		int dem = 0;
		Arrays.sort(cost);
		for(int i = length; i >= 0; i--) {
			if(dem != 2) {
				dem++;
				sum += cost[i];
			}else {
				dem = 0;
			}
		}
		return sum;
	}
}
