package Oops1;

public class Constractor1 {
	public static void main(String[] args) {
		
		Coil c=new Coil(250);
		Fan f=new Fan("fan",1500,c);		
		System.out.println(f);
		System.out.println(f.getBrand()+" "+f.getPrice());
		
	}

}
class Fan {
	private String brand;
	private int price;
	private Coil coil;
	
	public Fan(String brand,int price,Coil coil) {
		this.brand=brand;
		this.price=price;
		this.coil=coil;
	}
	public String toString() {
		return brand+" "+price+" "+coil;
	}
	public void setBrand(String brand) {
		this.brand=brand;
	}
	public String getBrand() {
		return brand;
	}
	public void setPrice(int price) {
		this.price=price;
	}
	public int getPrice() {
		return price;
	}
	
}
class Coil {
	private int capacity;
	public Coil (int capacity) {
		this.capacity=capacity;
	}
	public String toString() {
		return " "+capacity;
	}
	
}
