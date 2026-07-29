package easyLeetcode;

public class B125 {
	public static void main(String[] args) {
		System.out.println(isPalindrome(" "));
	}

	public static boolean isPalindrome(String s) {
		s = s.toLowerCase();
		String result = "";
		for(int i = 0; i < s.length(); i++) {
			if((int)s.charAt(i) >= 97 && (int)s.charAt(i) <= 122) {
				result += s.charAt(i);
			}
		}
//		System.out.println(result);
		for(int i = 0; i < result.length() / 2; i++) {
			if(result.charAt(i) != result.charAt(result.length() - i -1)) {
				return false;
			}
		}
		return true;
	}
}
