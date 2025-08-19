package jan_14;

import java.util.Arrays;
import java.util.LinkedHashSet;

public class Remove_duplicate_words_in_a_string {

	public static String dup(String a) {
		
		String[] b = a.split("\\s+");
		
		LinkedHashSet<String> hs = new LinkedHashSet<String>();
		
		StringBuffer sb = new StringBuffer();
		for(String i : b) {
			
			if(!hs.contains(i)) {
				hs.add(i);
				sb.append(i).append(" ");
			}
		}
		
		return sb.toString().trim();
	}
	public static void main(String[] args) {
		
		String a = "gaurav is running and gaurav is also sleeping and gaurav is running with bat";
		String ans = dup(a);
		System.out.println(ans);
		
		System.out.println("========================================");
		
		//using streams
		Arrays.stream(a.split("\\s+")).distinct().forEach(i -> System.out.println(i));
	}

}
