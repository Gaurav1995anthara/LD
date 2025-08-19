package feb_all;

public class Length_of_Last_Word {

	public static void len(String a) {
		
		a = a.trim();
		String b[] = a.split("\\s+");
		
		String last = b[b.length-1];
		System.out.println(last + "----" + last.length());
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "   fly me   to   the moon  ";
		len(a);
	}

}
