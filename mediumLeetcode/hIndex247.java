package mediumLeetcode;

import java.util.Arrays;
import java.util.Comparator;

public class hIndex247 {
	public static void main(String[] args) {
		int [] arr = {1,3,1};
		System.out.println(hIndex(arr));
	}

	public static int hIndex(int[] citations) {
		int dem = 0;
		for(int i = 0; i < citations.length; i++) {
			for(int j = i ; j < citations.length; j++) {
				if(citations[i] < citations[j]) {
					int swap = citations[i];
					citations[i] = citations[j];
					citations[j] = swap;
				}
			}
		}
		for(int i = 0; i < citations.length; i++) {
			if(citations[i] > dem) {
				dem++;
			}else {
				return dem;
			}
		}
		return dem;
		
	}
}
