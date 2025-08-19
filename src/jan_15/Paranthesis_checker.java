package jan_15;

import java.util.Stack;

public class Paranthesis_checker {

	public static boolean para(String a) {
		
		Stack<Character> s = new Stack<Character>();
		
		for(int i=0; i<a.length(); i++) {
			
			char c = a.charAt(i);
			
			if(c == '(' || c == '[' || c == '{') {
				s.push(c);
			}else if(s.isEmpty()) {
				return false;
			}else if(!(s.peek() == '(' && c == ')' || s.peek() == '[' && c == ']' || s.peek() == '{' && c == '}')) {
				return false;
			}else {
				s.pop();
			}
		}
		return s.isEmpty();
		
	}
	public static void main(String[] args) {
		
		String a = "{(([]))}";
		boolean ans = para(a);
		System.out.println(ans);

	}

}
