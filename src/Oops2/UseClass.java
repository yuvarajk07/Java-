package Oops2;

class Car {
	String brand;
	int cc;
	
	public int netPrice(int price) {
		return price+(price*3/100);
		
	}
}

class SportsCar extends Car{
	float weight;
}
public class UseClass {
	
	public static void main(String[] args) {
		
		SportsCar s=new SportsCar();
		s.brand="Yuvara";
		s.cc=1200;
		s.weight=500.0f;
		
		System.out.println(s.netPrice(10000));
		System.out.println(s.brand+" "+s.cc);
	}
	
}

