package Function;

public class UseTables {
	public static void main(String[] args) {

		Tables t = new Tables();

		System.out.println(t.square(4));
		t.cub(6);
		System.out.println(t.evenOrOdd(7));
		int maxs = t.max(50, 60);
		System.out.println(maxs);
		t.table(6);
	}

}
