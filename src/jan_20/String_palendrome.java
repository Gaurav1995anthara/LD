package jan_20;

public class String_palendrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "nitin";
		boolean flag = true;
		char c[] = s.toCharArray();
		int j = c.length-1;
		for(int i=0; i<c.length/2; i++) {
			
			if(c[i] != c[j]) {
				flag = false;
			}else {
				j--;
			}
		}
		
		if(flag) {
			System.out.println("Palendrome");
		}else {
			System.out.println("Not Palendrome");
		}
	}

}
