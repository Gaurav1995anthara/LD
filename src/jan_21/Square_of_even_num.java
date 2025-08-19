package jan_21;

import java.util.Arrays;

public class Square_of_even_num {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {1,4,3,6,8};
		
		for(int i=0; i<a.length; i++) {
			
			if(a[i]%2 == 0) {
				
				a[i] = a[i] * a[i];
			}else {
				a[i] = a[i];
			}
		}
		
		System.out.println(Arrays.toString(a));
	}

}
