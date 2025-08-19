package jan_14;

import java.util.stream.IntStream;

public class Java_program_to_find_all_the_substring_of_a_given_string {

	public static void subString(String a) {
		
		for(int i=0; i<a.length(); i++) {
			
			for(int j=i+1; j<=a.length(); j++) {
				
				System.out.println(a.substring(i, j));
			}
		}
		
	}
	public static void main(String[] args) {
		
		String a = "abcd";
		subString(a);
		
		System.out.println("===================");
		
		IntStream.range(0, a.length())
		.forEach(i -> IntStream.range(i+1, a.length()+1)
				.mapToObj(j -> a.substring(i, j))
				.forEach(System.out::println)
				);

	}

}
