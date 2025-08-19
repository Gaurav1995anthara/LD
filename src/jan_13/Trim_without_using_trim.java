package jan_13;

public class Trim_without_using_trim {

	public static String reverse(String a) {
		
		int start = 0;
		
		while(start < a.length() && a.charAt(start) == ' ') {
			start++;
		}
		
		int end = a.length()-1;
		
		while(end >= 0 && a.charAt(end) == ' ') {
			end--;
		}
		
		return a.substring(start, end+1);
	}
	
	public static String reverse1(String a) {
		
		a = a.replaceAll("\\s+", " ");
		
		int start = 0;
		
		while(start < a.length() && a.charAt(start) == ' ') {
			start++;
		}
		
		int end = a.length()-1;
		
		while(end >=0 && a.charAt(end) == ' ') {
			end--;
		}
		
		return a.substring(start, end+1);
		
	}
	public static void main(String[] args) {
		
		String a = "    gaurav    is running   at  the hall      ";
		String ans = reverse(a);
		System.out.println(ans);

		String ans1 = reverse1(a);
		System.out.println(ans1);
	}

}
