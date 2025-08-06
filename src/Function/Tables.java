package Function;

public class Tables {
	public int square(int a) {
		return a * a;
	}

	public void cub(int a) {
		System.out.println(a * a * a);
	}

	public String evenOrOdd(int a) {
		if (a % 2 == 0) {
			return "Even Number";
		} else {
			return "Odd Number";
		}
	}

	public int max(int a, int b) {
		if (a > b) {
			return a;

		} else {
			return b;
		}
	}

	public void table(int a) {
		System.out.println("Multiplication Table of " + a + ":");
		for (int i = 1; i <= 20; i++) {
			System.out.println(i + " x " + a + " = " + (a * i));
		}
	}

}
