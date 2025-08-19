package jan_15;

import java.util.Arrays;

public class Move_zero_to_end {

	public static String move(int[] a) {
		
		int index = 0;
		
		for(int i=0; i<a.length; i++) {
			
			if(a[i]!=0) {
				a[index] = a[i];
				index++;
			}
		}
		
		while(index < a.length) {
			a[index] = 0;
			index++;
		}
		
		return Arrays.toString(a);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a = {7, 0, 1, 0, 3, 12, 0};
		String ans = move(a);
		System.out.println(ans);
	}

}
