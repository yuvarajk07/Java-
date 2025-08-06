package Oops1;

public class Encapsulation2 {
	public static void main(String[] args) {
		
		Lens l=new Lens();
		l.setBrand("Sony");
		l.setFocalLengeth(50);
		l.setAperture(1.8);
		
		Camera c=new Camera();
		c.setBrand("SONY");
		c.setModel("se150f18");
		c.setPrice(120000);
		c.setLens(l);
		
		System.out.println(c.getBrand()+" "+c.getModel()+" "+c.getPrice());
		System.out.println(c.getLens().getBrand()+" "+c.getLens().getFocalLengeth()+" "+c.getLens().getAperture());
	}

}	

class Camera {
	private String brand;
	private String model;
	private int price;
	private Lens lense;
	
	public void setBrand (String brand) {
		this.brand=brand;
	}
	public String getBrand() {
		return brand;
	}
	public void setModel(String model) {
		this.model=model;
	}
	public String getModel() {
		return model;
	}
	public void setPrice(int price) {
		this.price=price;
	}
	public int getPrice() {
		return price;
	}
	public void setLens(Lens lense) {
		this.lense=lense;
	}
	public Lens getLens() {
		return lense;
	}
	
	
}
class Lens {
	private String brand;
    private int focalLength; 
    private double aperture;
    
    public void setBrand(String brand) {
    	this.brand=brand;
    }
    public String getBrand() {
    	return brand;
    }
    public void setFocalLengeth(int focal) {
    	focalLength=focal;    }
    public int getFocalLengeth() {
    	return focalLength;
    }
    public void setAperture(double aperture) {
    	this.aperture=aperture;
    }
    public double getAperture() {
    	return aperture;
    }
}
