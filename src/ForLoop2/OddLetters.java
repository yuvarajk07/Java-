package ForLoop2;

public class OddLetters {

	public static void main(String[] args) {

		String[] letters = { "Yuvaraj", "Kumar", "Lokesh", "Paari", "Imaya", "Vishal" };

		for (int i = 0; i < letters.length; i++) {

			if (letters[i].length() % 2 == 1) {

				System.out.println("Odd Letter :" + letters[i]);

			}
		}
	}
}
