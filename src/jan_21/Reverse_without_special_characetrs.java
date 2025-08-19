package jan_21;

public class Reverse_without_special_characetrs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gau$ra@v var!!ma*";
		String b[] = a.split("\\s+");
		char temp;
		StringBuffer ans = new StringBuffer();
		
		for(int k=0;k<b.length;k++) {
			
			char c[] = b[k].toCharArray();
			int i = 0;
			int j = c.length-1;
			
			while(i < j) {
				
				if(Character.isAlphabetic(c[i]) && Character.isAlphabetic(c[j]))
				{
				temp = c[i];
				c[i] = c[j];
				c[j] = temp;
				i++;
				j--;
				}else if(!Character.isAlphabetic(c[i])) {
					i++;
				}else if(!Character.isAlphabetic(c[j])) {
					j--;
				}
			}
			
			ans.append(String.valueOf(c)).append(" ");
		}
		
		System.out.println(ans.toString());
		
		
		// practice complete reverse
		
		System.out.println("================================");
		
		// Complete Reverse
		
		String a1 = "gau$ra@v var!!ma*";
		String[] b1 = a1.split("\\s+");
		
		StringBuffer sb1 = new StringBuffer();
		
		for(int i=0; i<b1.length; i++) {
			
			sb1.append(new StringBuffer(b1[i]).reverse()).append(" ");
		}
		
		System.out.println(sb1.toString().trim());
	}

}
