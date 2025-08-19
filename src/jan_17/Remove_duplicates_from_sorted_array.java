package jan_17;

import java.util.ArrayList;

public class Remove_duplicates_from_sorted_array {

	public static void main(String[] args) {
		
		int[] nums = {1,1, 2, 2, 3, 4, 4, 5};
		
		ArrayList<Integer> er = new ArrayList<Integer>();
		
		for(int i : nums) {
			
			if(!er.contains(i)) {
				er.add(i);
			}
		}
		
		System.out.println(er);
	}
}
