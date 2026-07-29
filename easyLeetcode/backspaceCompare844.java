package easyLeetcode;

import java.util.Stack;

public class backspaceCompare844 {
	public static void main(String[] args) {

	}

	public static boolean backspaceCompare(String s, String t) {
		Stack<Character> s1 = new Stack<Character>();
		Stack<Character> s2 = new Stack<Character>();
			
		for(int i = 0; i < s.length(); i++) {
			if(s.charAt(i) == '#' && !s1.empty()) {
				s1.pop();
			}else if(s.charAt(i) != '#') {
				s1.add(s.charAt(i));
			}
		}
		
		for(int i = 0; i < t.length(); i++) {
			if(t.charAt(i) == '#' && !s2.empty()) {
				s2.pop();
			}else if(t.charAt(i) != '#') {
				s2.add(t.charAt(i));
			}
		}
		
		return s1.equals(s2);
	}
}
