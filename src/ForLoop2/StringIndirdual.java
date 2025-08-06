package ForLoop2;

public class StringIndirdual {

	public static void main(String[] args) {

		String[] letter = new String[5];
		int count = 0;

		letter[0] = "Yuvaraj";
		letter[1] = "Raji";
		letter[2] = "Kmar";
		letter[3] = "Lokesh";
		letter[4] = "Yuva";
		String max = letter[0];
		for (int i = 0; i < letter.length; i++) {
			count++;

			if (letter[i].length() > max.length()) {

				max = letter[i];

			}

		}
		System.out.println(max);
		System.out.println(count);

	}

}
