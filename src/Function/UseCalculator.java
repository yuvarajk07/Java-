package Function;

public class UseCalculator {
	public static void main(String[] args) {
		Calculator c = new Calculator();
		System.out.println(c.add(4, 6));
		System.out.println(c.sub());
		c.multi(4, 5);
		c.div();
	}

}
