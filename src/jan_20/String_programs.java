package jan_20;

public class String_programs {

	public static void main(String[] args) {
		
		String a = "ab ui nn bbb cc de oqk";
		String b[] = a.split("\\s+");
		
		StringBuffer sb = new StringBuffer();
		char prev = 0;
		for(String i : b) {
			
			char c[] = i.toCharArray();
			
			for(int j=0;j<c.length;j++) {
				
				if(c[j]!=prev) {
					sb.append(c[j]);
					prev = c[j];
				}
			}
			
			sb.append(" ");
		}
		
		System.out.println(sb.toString());
		
	}

}
