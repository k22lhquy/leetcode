package easyLeetcode;

public class construct2DArray2022 {
	public static void main(String[] args) {

	}

	public static int[][] construct2DArray(int[] original, int m, int n) {
		int [][]arrR = {};
		if(original.length != m * n) {
			return arrR;
		}
		int [][] arr = new int [m][n];
		int x = 0;
		int y = 0;
		for(int i = 0; i < original.length; i++) {
			arr[x][y++] = original[i];
			if(y == n) {
				y = 0;
				x++;
			}
		}
		return arr;
	}
}
