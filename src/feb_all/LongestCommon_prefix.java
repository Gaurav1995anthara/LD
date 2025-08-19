package feb_all;

public class LongestCommon_prefix {
	
	public static String lcp(String[] strs1) {
		
		 if (strs1 == null || strs1.length == 0) return "";
		 
		String prefix = strs1[0];
		
		for(int i=1; i<strs1.length; i++) {
			
			while(strs1[i].indexOf(prefix) != 0) {
				
				prefix = prefix.substring(0, prefix.length()-1);
				
				if(prefix.isEmpty()) {
					return "";
				}
			}
		}
		
		return prefix;
	}

	public static void main(String[] args) {
		
		 String[] strs1 = {"flower", "flow", "flight"};
		 String ans = lcp(strs1);
		 System.out.println(ans);

	}

}
