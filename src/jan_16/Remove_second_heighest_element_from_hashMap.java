package jan_16;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Remove_second_heighest_element_from_hashMap {

	public static void main(String[] args) {

		HashMap<Character, Integer> hm = new HashMap<Character, Integer>();
		hm.put('A', 10);
		hm.put('B', 5);
		hm.put('C', 30);
		hm.put('D', 50);
		hm.put('E', 20);

		ArrayList<Integer> ar = new ArrayList<Integer>(hm.values());
		Collections.sort(ar, Collections.reverseOrder());

		Integer second = ar.get(1);

		for (Map.Entry<Character, Integer> entry : hm.entrySet()) {

			if (entry.getValue() != second) {
				System.out.println(entry.getKey() + "---" + entry.getValue());
			}
		}
		
		System.out.println("========== get the second heighest key or value ===========");

		for (Map.Entry<Character, Integer> entry1 : hm.entrySet()) {

			if (entry1.getValue() == second) {
				System.out.println(entry1.getKey() + "---" + entry1.getValue());
			}
		}
	}

}
