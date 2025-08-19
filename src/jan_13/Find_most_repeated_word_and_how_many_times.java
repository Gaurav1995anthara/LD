package jan_13;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Find_most_repeated_word_and_how_many_times {

	public static void dup(String a) {
		
		String[] b =a.split("\\s+");
		LinkedHashMap<String,Integer> hm = new LinkedHashMap<String,Integer>();
		
		for(String i : b) {
			
			if(!hm.containsKey(i)) {
				hm.put(i, 1);
			}else {
				hm.put(i, hm.get(i)+1);
			}
		}
		
		int max = 0;
		String ans = null;
		
		for(Map.Entry<String, Integer> entry : hm.entrySet()) {
				
			if(entry.getValue() >= max) {
				max = entry.getValue();
				ans = entry.getKey();
			}
		}
		
		System.out.println(ans + "--->" + max);
	}
	public static void main(String[] args) {

		String a = "gaurav is running and gaurav is also sleeping and gaurav is running with bat";
		dup(a);
		
		System.out.println("==============================");
		
		Arrays.stream(a.split("\\s+"))
		.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet().stream()
		.max(Map.Entry.comparingByValue()).ifPresent(i -> System.out.println(i.getKey()+"-->"+i.getValue()));   // Learn
		
		
		System.out.println("==============================");
		
		Optional<Entry<String, Long>> maxEntry =  Arrays.stream(a.split("\\s+"))
		.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet().stream()
		.max(Map.Entry.comparingByValue());
		
		System.out.println(maxEntry.get().getKey()+"--->"+maxEntry.get().getValue());
		
		System.out.println("======================================================");
		
		  Map<String, Long> wordCounts = Arrays.stream(a.split("\\s+"))
                  .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

// Step 2: Find the maximum frequency
		  long maxCount = wordCounts.values().stream()
				  .max(Long::compare)
				  .orElseThrow(() -> new NoSuchElementException("No words found"));

// Step 3: Filter and print all words with the maximum count
		  wordCounts.entrySet().stream()
		  .filter(entry -> entry.getValue() == maxCount)  // Filter for the max frequency
		  .forEach(entry -> System.out.println(entry.getKey() + "--->" + entry.getValue()));

	}

}
