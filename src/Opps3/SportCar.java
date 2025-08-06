package Opps3;

public class SportCar implements Car{
	public void getName(String name) {
		System.out.println(name);
	}
	public int getPrice(int price) {
		return price;
	}
	public String getColor() {
		return "Black";
	}
	@Override
	public void getRatings() {
		System.out.println("3.4");
		
	}
}
