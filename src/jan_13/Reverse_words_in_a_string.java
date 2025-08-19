package jan_13;

public class Reverse_words_in_a_string {

	public static String reverse(String a) {
		
		String[] b = a.split("\\s+");
		StringBuffer sb = new StringBuffer();		
		for(int i=b.length-1;i>=0;i--) {			
			if(i!=0) {
				sb.append(b[i]).append(" ");
			}else {
				sb.append(b[i]);
			}
		}
			return sb.toString();
	}
	public static void main(String[] args) {
		
		String a = "gaurav is running in the park";
		String ans = reverse(a);
		System.out.println(ans);

	}

}
