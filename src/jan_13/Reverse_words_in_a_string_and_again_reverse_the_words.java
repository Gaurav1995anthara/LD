package jan_13;

public class Reverse_words_in_a_string_and_again_reverse_the_words {

	public static String reverse(String a) {
		
		String[] b = a.split("\\s+");
		StringBuffer sb = new StringBuffer();
		
		for(int i=b.length-1;i>=0;i--) {
			
			if(i!=0) {
				sb.append(new StringBuffer(b[i]).reverse()).append(" ");
			}else {
				sb.append(new StringBuffer(b[i]).reverse());
			}
		}
		
		return sb.toString();
	}
	public static void main(String[] args) {
		

		String a = "gaurav is running";
		String ans = reverse(a);
		System.out.println(ans);
	}

}
