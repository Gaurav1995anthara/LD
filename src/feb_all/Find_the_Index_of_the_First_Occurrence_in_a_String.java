package feb_all;

public class Find_the_Index_of_the_First_Occurrence_in_a_String {

	public static int FC(String a, String b) {
		
		int ans = a.indexOf(b);
		return ans;
	}
	public static void main(String[] args) {
	
		String a = "sadbutsad";
		String b = "sad";
		
		int ans = FC(a,b);
		System.out.println(ans);
	}

}
