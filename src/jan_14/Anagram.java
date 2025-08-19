package jan_14;

import java.util.Arrays;

public class Anagram {

	public static boolean anagram(String a, String b) {

		
		if (a.length() != b.length()) {
			return false;
		}else {
			
			char c[] = a.toCharArray();
			char d[] = b.toCharArray();
			
			Arrays.sort(c);
			Arrays.sort(d);
			
			if(String.valueOf(c).equalsIgnoreCase(String.valueOf(d))) {
				return true;
			}else {
				return false;
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "nitin";
		String b = "tiinn";

		boolean ans = anagram(a, b);
		System.out.println(ans);

	}

}
