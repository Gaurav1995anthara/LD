package jan_19;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Find_third_largest_number_in_an_array {

	public static void main(String[] args) {
		
		int a[] = {2,4,1,5,3,6};
		
		ArrayList<Integer> ar = new ArrayList<Integer>();
		
		for(int i : a) {
			
			ar.add(i);
		}
		
		Collections.sort(ar, Collections.reverseOrder());
		
		System.out.println(ar.get(2));
		

	}

}
