package easyLeetcode;

public class Solution {
	public static void main(String[] args) {
		int[][] arr = {
			    {1, 3},
			    {2, 6},
			    {8, 10},
			    {15, 18}
			};
		
	}

	public static int[][] merge(int[][] intervals) {
		int []arr = new int [10001];
		int [][]result = new int [10001][2];
		int first1 = 0;
		int last1 = 0;
		int k = 0;
		for(int i = 0; i < intervals.length; i++) {
			for(int j = intervals[i][0]; j <= intervals[i][1]; j++) {
				arr[j] = 1;
			}
		}
		for(int i = 0; i < 10000; i++) {
			if(arr[i] == 1 && first1 == 0) {
				first1 = i;
			}
			if(arr[i] == 1 && arr[i + 1] == 0) {
				last1 = i;
				result[k][0] = first1;
				result[k][1] = last1;
				first1 = 0;
				last1 = 0;
				k++;
			}
		}
		return result;
		
	}
}
