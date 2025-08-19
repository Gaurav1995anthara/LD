package jan_16;

public class Find_the_missing_number {

	public static void missing(int[] a) {
		
		int min = a[0];
		int max = a[a.length-1];
		
		int total1 = 0;
		int total2 = 0; 
		int fullTotal = 0;
		for(int i = min; i<=max; i++) {
			
			total1 = total1 + i;			
		}
		
		for(int i=0; i<a.length; i++) {
			
			total2 = total2 + a[i];
		}
	
		fullTotal = total1 - total2;
		
		System.out.println(fullTotal);
	}
	public static void main(String[] args) {
		
		int a[] = {8,9,11,12,13,14,15};
		missing(a);

	}

}
