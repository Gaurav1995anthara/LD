package jan_20;

import java.util.HashSet;

public class Arrays_sum_of_pairs {

	public static void main(String[] args) {

		int p[] = { -4, 2, 1, -1, -3, 0, 2, -2 };
		int sum = -2;
		// find pairs who's sum is equal to -2
		
		HashSet<String> seenpairs = new HashSet<>();
		HashSet<Integer> set = new HashSet<>();
		
		for(int num : p) {
			int ans = sum - num;
			if(set.contains(ans)) {
				String pair = "(" + ans + " , " + num + ")";
				if(!seenpairs.contains(pair)) {
					System.out.println(pair);
					seenpairs.add(pair);
				}
			}
			
			set.add(num);
		}

	}

}
