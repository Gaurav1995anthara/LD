package feb_all;

public class Palendrome {

	public static boolean pal(String s) {
		
		s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
		char c[] = s.toCharArray();
		boolean flag = true;
		int j = c.length-1;
		for(int i=0; i<c.length/2; i++) {
			
			if(String.valueOf(c[i]).equals(String.valueOf(c[j]))) {
				
				j--;
			}else {
				return false;
			}
		}
		return flag;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "A man, a plan, a! canal: Panama";
		boolean ans = pal(s);
		if(ans == true) {
			System.out.println("Palendrome");
		}else {
			System.out.println("not palendrome");
		}
	}

}
