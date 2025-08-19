package jan_17;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Find_second_largest_element_in_am_array {

	public static void main(String[] args) {
		
		Integer a[] = {45, 51, 28, 75, 49,52, 42};
		
		ArrayList<Integer> ar = new ArrayList<Integer>(Arrays.asList(a));
		
		Collections.sort(ar, Collections.reverseOrder());
		
		System.out.println(ar.get(1));
		
		System.out.println("==========================");
		
		int largest = 0;
		int secondlargest = 0;
		
		for(int i=0; i<a.length-1; i++) {
			
			if(a[i] > largest) {
				
				secondlargest = largest;
				largest = a[i];
			}else if(a[i] < largest && a[i] > secondlargest) {
				secondlargest = a[i];
			}
		}
		
		System.out.println(secondlargest);
	}

}
