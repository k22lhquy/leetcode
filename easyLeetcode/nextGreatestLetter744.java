package easyLeetcode;

public class nextGreatestLetter744 {
	public static void main(String[] args) {
		char [] arr = {'c','f','j'};
		System.out.println(nextGreatestLetter(arr, 'a'));
	}

	public static char nextGreatestLetter(char[] letters, char target) {
		for(int i = 0; i < letters.length; i++) {
			if((int)letters[i] - (int)target > 0) {
				return letters[i];
			}
		}
		return letters[0];
	}
}
