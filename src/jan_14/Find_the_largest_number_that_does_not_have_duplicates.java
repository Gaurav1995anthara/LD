package jan_14;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Find_the_largest_number_that_does_not_have_duplicates {

	public static void main(String[] args) {
		
		int a[] = {4,10,3,2,7,9,3,4,9,8,10};
		
		LinkedHashMap<Integer,Integer> hs = new LinkedHashMap<Integer,Integer>();
		
		for(int i : a) {
			
			if(!hs.containsKey(i)) {
				hs.put(i, 1);
			}else {
				hs.put(i, hs.get(i)+1);
			}
		}
		
		int max = 0;
		for(Map.Entry<Integer,Integer> entry : hs.entrySet()) {
			
			if(entry.getValue() == 1) {
				
				if(entry.getKey() > max) {
					max = entry.getKey();
				}
			}
		}

		System.out.println(max);
		
		System.out.println("========================================");
		
		//using streams
		
		Entry<Integer, Long> res = Arrays.stream(a).boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		.entrySet().stream().filter(i -> i.getValue() == 1).max(Map.Entry.comparingByKey()).get();
		
		System.out.println(res.getKey());
		
	}

}
