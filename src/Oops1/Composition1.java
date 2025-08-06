package Oops1;

public class Composition1 {
	public static void main(String[] args) {
		
		Engine e=new Engine();
		e.brand="Ford";
		e.cc=1800;
		
		Car c=new Car();
		c.brand="Ford";
		c.color="Blue";
		c.price=400000;
		c.engine=e;
		
		System.out.println(c.brand+" "+c.color+" "+c.price);
		System.out.println(c.engine.brand+" "+c.engine.cc);
		
	}

}

class Car {
	String brand;
	String color;
	int price;
	Engine engine;
	
	
}
class Engine {
	String brand;
	int cc;
}
