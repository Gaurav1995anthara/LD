package jan_13;

public class Reverse_words_there_itself {

	public static String reverse(String a) {
		
		String[] b = a.split("\\s+");
		StringBuffer sb = new StringBuffer();
		
		for(int i=0; i<b.length; i++) {
			
			if(i!=b.length-1) {
				sb.append(new StringBuffer(b[i]).reverse()).append(" ");
			}
			else {
				sb.append(new StringBuffer(b[i]).reverse());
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
