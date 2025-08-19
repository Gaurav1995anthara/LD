package jan_13;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Find_least_repeated_word_and_how_many_times {

	public static void dup(String a) {
		
		String[] b = a.split("\\s+");
		LinkedHashMap<String,Integer> hm = new LinkedHashMap<String,Integer>();
		
		for(String i : b) {
			
			if(!hm.containsKey(i)) {
				hm.put(i, 1);
			}else {
				hm.put(i, hm.get(i)+1);
			}
		}
		
		int min = a.length();
		String ans = null;
		
		for(Map.Entry<String, Integer> entry : hm.entrySet()) {
			
			if(entry.getValue() < min) {
				min = entry.getValue();
				ans = entry.getKey();
			}
		}
		
		System.out.println(ans+"--->"+min);
	}
	public static void main(String[] args) {
	
		String a = "gaurav is running and gaurav is also sleeping and gaurav is running with bat";
		dup(a);

		System.out.println("========================");
		
		 Map<String, Long> wordCounts = Arrays.stream(a.split("\\s+"))
                 .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		 long minCount = wordCounts.values().stream()
				 .min(Long::compare)
				 .orElseThrow(() -> new NoSuchElementException("No words found"));

		 wordCounts.entrySet().stream()
		 .filter(entry -> entry.getValue() == minCount)
		 .forEach(entry -> System.out.println(entry.getKey() + "--->" + entry.getValue()));
		
	}

}
