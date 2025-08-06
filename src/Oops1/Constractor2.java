package Oops1;

public class Constractor2 {

		public static void main(String[] args) {
			
			Coils c=new Coils(250);
			Fans d = new Fans("Fans",2500,c);
			
			System.out.println(d);
			
		}

	}
	class Fans {
		private String brand;
		private int price;
		private Coils coil;
		
		public Fans(String brand,int price,Coils coil) {
			this.brand=brand;
			this.price=price;
			this.coil=coil;
		}
		public String toString() {
			return brand+" "+price+" "+coil;
		}
	}
	class Coils {
		private int capacity;
		public Coils (int capacity) {
			this.capacity=capacity;
		}
		public String toString() {
			return " "+capacity;
		}
		
	}


