package jan_18;

import java.util.LinkedHashMap;
import java.util.Map;

public class String_compression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "aaabbcc";   //a3b2c2
		
		char c[] = a.toCharArray();
		LinkedHashMap<Character,Integer> hm = new LinkedHashMap<>();
		
		for(char i : c) {
			
			if(!hm.containsKey(i)) {
				hm.put(i,1);
			}else {
				hm.put(i, hm.get(i)+1);
			}
		}
		
		StringBuffer sb = new StringBuffer();
		
		for(Map.Entry<Character, Integer> entry : hm.entrySet()) {
			
			sb.append(entry.getKey()).append(entry.getValue());
		}
		
		System.out.println(sb.toString());
	}

}
