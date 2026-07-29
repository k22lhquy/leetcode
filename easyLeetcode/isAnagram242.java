package easyLeetcode;

import java.util.Arrays;

public class isAnagram242 {
	public static void main(String[] args) {
		System.out.println(isAnagram("anagramz", "nagaramz"));
	}

	public static boolean isAnagram(String s, String t) {
		if(s.length() != t.length()) {
			return false;
		}
		int [] arrS = new int [26];
		int [] arrT = new int [26];
		for(int i = 0; i < s.length(); i++) {
			arrS[(int)s.charAt(i) - 97] ++;
			arrT[(int)t.charAt(i) - 97] ++;
		}
		return Arrays.equals(arrS, arrT);
	}
}
