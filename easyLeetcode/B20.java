package easyLeetcode;

import java.util.Stack;

public class B20 {
	public static void main(String[] args) {
		String s = "[(((())))]";
		System.out.println(isValid(s));
	}

	public static boolean isValid(String s) {
		String mo = "{[(";
		String dong = "}])";
		Stack<Character> characters = new Stack<Character>();
		if(s.length() == 0) {
			return true;
		}
		for(int i = 0; i < s.length(); i++) {
			if(mo.indexOf(s.charAt(i)) != -1) {
				characters.add(s.charAt(i));
			}else {
				if(characters.empty()) {
					return false;
				}else {
					if(mo.indexOf(characters.get(characters.size() - 1)) != dong.indexOf(s.charAt(i))) {
						return false;
					}
					characters.pop();
				}
			}
//			characters.forEach((x) -> {
//				System.out.print(x);
//			});
//			System.out.println();
		}
		
		return characters.empty();
	}
	
	
}
