package easyLeetcode;

public class largestAltitude1732 {
	public static void main(String[] args) {
		int []gain = {-5,1,5,0,-7};
		System.out.println(largestAltitude(gain));
	}

	public static int largestAltitude(int[] gain) {
		int max = 0;
		int count = 0;
		for(int i = 0; i < gain.length; i++) {
			count += gain[i];
			max = Math.max(max, count);
		}
		return max;
	}
}
