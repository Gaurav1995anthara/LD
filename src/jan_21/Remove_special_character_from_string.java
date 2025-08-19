package jan_21;

import java.util.regex.Pattern;

public class Remove_special_character_from_string {

	public static void main(String[] args) {
		
		String a = "gaur&av var*ma!";
		char c[] = a.toCharArray();
		String reg = "[a-zA-Z0-9 ]";
		StringBuffer sb = new StringBuffer();
		
		
		for(int i=0; i<c.length; i++) {
			
			if(Pattern.matches(reg, String.valueOf(c[i]))) {
				sb = sb.append(c[i]);
			}
		}
		
		System.out.println(sb.toString());
		
	}

}
