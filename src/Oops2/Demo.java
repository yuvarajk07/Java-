package Oops2;

public class Demo {
	public static void main(String[] args) {
	
		Android a=new Android("Oppo",25000,11);
		System.out.println(a);
		
	}	
}



class Mobile {
	private String brand;
	private int price;
	
	public Mobile(String brand, int price) {
		this.brand=brand;
		this.price=price;
	}
	public String toString() {
		return brand+""+price;
	}

}
class Android extends Mobile{
	private int os;
	
	public Android(String brand, int price, int os) {
		super(brand,price);
		this.os=os;
	}
	public String toString () {
		return super.toString()+" "+os;
	}
}
