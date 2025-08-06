package Collection1;

public class Shirt {

	private boolean isFullSleeve;
	private char sizeCode;
	private String color;
	private int quantityInStock;
	private float price;

	public Shirt(boolean isFullSleeve, char sizeCode, String color, int quantityInStock, float price) {
		this.isFullSleeve = isFullSleeve;
		this.sizeCode = sizeCode;
		this.color = color;
		this.quantityInStock = quantityInStock;
		this.price = price;
	}

	public boolean getisFullSleeve() {
		return isFullSleeve;
	}

	public void setFullSleeve(boolean isFullSleeve) {
		this.isFullSleeve = isFullSleeve;
	}

	public char getSizeCode() {
		return sizeCode;
	}

	public void setSizeCode(char sizeCode) {
		this.sizeCode = sizeCode;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public int getQuantityInStock() {
		return quantityInStock;
	}

	public void setQuantityInStock(int quantityInStock) {
		this.quantityInStock = quantityInStock;
	}

	public float getPrice() {
		return price;
	}

	public void setPrice(float price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Shirt [isFullSleeve=" + isFullSleeve + ", sizeCode=" + sizeCode + ", color=" + color
				+ ", quantityInStock=" + quantityInStock + ", price=" + price + "]";
	}
	
	

}
