package jan_18;

public class String_fetch_numbers_and_add {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "ga6ur39van1vit0h9";
		char c[] = a.toCharArray();
		int count = 0;

		for (int i = 0; i < c.length; i++) {

			if (Character.isDigit(c[i])) {

				count = count + Integer.parseInt(String.valueOf(c[i]));
			}
		}

		System.out.println(count);
	}

}
