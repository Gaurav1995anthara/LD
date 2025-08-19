package jan_13;

public class Reverse_Complete {

	public static String reverse(String a) {
		
		char[] c = a.toCharArray();
		char temp;
		
		for(int i=0;i<c.length/2;i++) {      // here (length/2)
			
			temp = c[i];
			c[i] = c[c.length-i-1];
			c[c.length-i-1] = temp;
		}
		
		return String.valueOf(c);
		
	}
	
	public static String reverse1(String a) {
		
		StringBuffer sb = new StringBuffer(a);
		return sb.reverse().toString();
		
	}
	public static void main(String[] args) {
		

		String a = "gaurav varma";
		String ans = reverse(a);
		System.out.println(ans);
		
		String ans1 = reverse1(a);
		System.out.println(ans1);
	}

}
