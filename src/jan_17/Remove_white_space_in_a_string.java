package jan_17;

public class Remove_white_space_in_a_string {

	public static void main(String[] args) {
		
		String a = "gau#%rav*    i!s a         ru&@nning";
		a = a.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(a);

		
		String b = "gau#%rav*    i!s a         ru&@nning";
		b = b.replaceAll("\\s+", " ").replaceAll("[^a-zA-Z0-9 ]", "");
		System.out.println(b);
	}

}
