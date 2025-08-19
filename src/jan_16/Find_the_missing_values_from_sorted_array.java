package jan_16;

import java.util.ArrayList;

public class Find_the_missing_values_from_sorted_array {

	public static void missing(int[] arr) {
		
		ArrayList<Integer> ar = new ArrayList<Integer>();
		
		int diff;
		
		for(int i=0; i<arr.length-1; i++) {
			
			diff = arr[i+1] - arr[i];
			
			if(diff > 1) {
				
				for(int j=1;j<diff;j++) {
					ar.add(arr[i]+j);
				}
			}
		}
		
		System.out.println(ar);
	}
	public static void main(String[] args) {

		int arr[] = { 6, 7, 10, 11, 13 , 17};
		missing(arr);

	}

}
