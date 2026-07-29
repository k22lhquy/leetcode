package mediumLeetcode;

public class longestPalindrome5 {
	public static void main(String[] args) {
		System.out.println(longestPalindrome("cc"));
	}
	// time (n ^ 3)
//	public static String longestPalindrome(String s) {
//	    if (s == null || s.length() == 0) return "";
//	    String result = "";
//	    for (int i = 0; i < s.length(); i++) {
//	        for (int j = i; j < s.length(); j++) {
//	            String sub = s.substring(i, j + 1);
//	            if (checkPalindrome(sub)) {
//	                if (sub.length() > result.length()) {
//	                    result = sub;
//	                }
//	            }
//	        }
//	    }
//
//	    return result;
//	}
//	
//	public static boolean checkPalindrome(String s) {
//		for(int i = 0; i < s.length()/2; i++) {
//			if(s.charAt(i) != s.charAt(s.length() - i - 1)) {
//				return false;
//			}
//		}
//		return true;
//	}
	public static String longestPalindrome(String s) {
	    if (s == null || s.length() < 1) return "";
	    int start = 0, end = 0;
	    for (int i = 0; i < s.length(); i++) {
	        int len1 = expand(s, i, i);     // odd
	        int len2 = expand(s, i, i + 1); // even
	        int len = Math.max(len1, len2);
	        if (len > end - start) {
	            start = i - (len - 1) / 2;
	            end = i + len / 2;
	        }
	    }
	    return s.substring(start, end + 1);
	}

	private static int expand(String s, int l, int r) {
	    while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
	        l--;
	        r++;
	    }
	    return r - l - 1;
	}
	
	
}
