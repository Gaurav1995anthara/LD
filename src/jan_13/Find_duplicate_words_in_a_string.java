package jan_13;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Find_duplicate_words_in_a_string {

	public static void dup(String a) {
		
		String[] b = a.split("\\s+");
		
		HashMap<String,Integer> hm = new HashMap<String,Integer>();
		
		for(String i : b) {
			
			if(!hm.containsKey(i)) {
				hm.put(i, 1);
			}else {
				hm.put(i, hm.get(i)+1);
			}
		}
		
		for(Map.Entry<String,Integer> entry : hm.entrySet()) {
			
			if(entry.getValue()>1) {
				System.out.println(entry.getKey());
			}
		}
	}
	
	
	public static void main(String[] args) {
		
		String a = "gaurav is running and gaurav is also sleeping and gaurav is running with bat";
		dup(a);
		
		System.out.println("===========================");
		// using java streams
		
		Arrays.stream(a.split("\\s+"))
		.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet().stream()
		.filter(i -> i.getValue()>1)
		.forEach(i -> System.out.println(i.getKey() + "--->" + i.getValue()));

	}

}
