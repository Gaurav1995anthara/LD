package feb_all;

public class Parity {

	public static boolean parity(int[] a) {
		
		
		boolean flag = true;
		
		if(a.length == 1) {
			return true;
		}
		
		for(int i=0; i<a.length-1; i++) {
			
			if((a[i]%2 == 0 && a[i+1]%2 != 0 ) || ( a[i]%2 != 0 && a[i+1]%2 == 0 )) {
				flag = true;
			}else {
				return false;
			}
		}
		return flag;
		
	}
	public static void main(String[] args) {
	

		int[] a = {2,1,4};
	//	int[] a = {4,3,1,6};
	//	int[] a = {7};
		
		
		boolean ans = parity(a);
		if(ans == true) {
			System.out.println("it's a parity");
		}else {
			System.out.println("it's not a parity");
		}
	}

}
