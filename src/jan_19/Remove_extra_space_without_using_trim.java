package jan_19;

public class Remove_extra_space_without_using_trim {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "    gaurav    is running      and    "; 
		
		int start = 0;
		
		while(start < s.length() && s.charAt(start) == ' ') {
			start++;
		}
		
		int end = s.length()-1;
		
		while(end >= 0 && s.charAt(end) == ' ') {
			end--;
		}
		
		System.out.println("-->"+s.substring(start, end+1)+"---->");
		
		System.out.println("==================================================");
		
		String p = "    gaurav    is running      and    "; 
		
		int start1 = 0;
		
		while(start1 < p.length() && p.charAt(start1) == ' ') {
			start1++;
		}
		
		int end1 = p.length()-1;
		
		while(end1 >= 0 && p.charAt(end1) == ' ') {
			end1--;
		}
		
		System.out.println("--->"+p.substring(start1, end1+1).replaceAll("\\s+", " ")+"<---");
	}

}
