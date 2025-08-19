package jan_19;

public class Fine_the_number_of_Vowels {

	public static void main(String[] args) {
		
		String a = "GauRAv";
		
		String reg = "[AEIOUaeiou]";
		int vowels = 0;
		String vol = "";
		char c[] = a.toCharArray();
		
		for(int i=0; i< c.length; i++) {
			
			if(reg.contains(String.valueOf(c[i]))) {
				vowels++;
				vol = vol + String.valueOf(c[i]);
			}
		}
		
		System.out.println(vol + "--- " + vowels);

	}

}
