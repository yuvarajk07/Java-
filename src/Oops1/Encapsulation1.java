package Oops1;

public class Encapsulation1 {
	public static void main(String[] args) {
		
		Battery b=new Battery();
		b.setCapacity(50000);
		b.setModel("Redmi");
		
		Moblie m=new Moblie();
		m.setBrand("Redmi");
		m.setPrice(14000);
		m.setBattery(b);
		System.out.println(m.getBrand()+" "+m.getPrice()+" "+m.getBattery().getCapacity()+" "+m.getBattery().getModel());
	}
	

}
class Moblie {
	private String brand;
	private int price;
	Battery battery;
	
	public void setBrand(String brand) {
		this.brand=brand;
	}
	public String getBrand() {
		return brand;
	}
	public void setPrice(int p) {
		price=p;
	}
	public int getPrice() {
		return price;
	}
	public void setBattery(Battery battery) {
		this.battery=battery;
	}
	public Battery getBattery() {
		return battery;
	}
}
class Battery {
	private int capacity;
	private String model;
	
	public void setCapacity(int cap) {
		capacity=cap;
	}
	public int getCapacity() {
		return capacity;
	}
	public void setModel(String model) {
		this.model=model;
	}
	
	public String getModel() {
		return model;
	}
	
}
