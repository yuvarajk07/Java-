package Java8;

public class UseCar {
	public static void main(String[] args) {
		
		Car.getName();
		SportsCar s=new SportsCar();
		s.getPrice();
	}
}
interface Car {
	public static void getName() {
		System.out.println("MARUTHI");
	}
	public default void getPrice() {
		System.out.println("3000000");
	}
}

class SportsCar implements Car {
	

	public void getPrice() {
		System.out.println("300405900");
	}
}