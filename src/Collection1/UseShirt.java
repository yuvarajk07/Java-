package Collection1;

import java.util.ArrayList;

public class UseShirt {
	public static void main(String[] args) {
		
		
		Shirt s1=new Shirt(false,'L',"Black",1,3.200f);
		Shirt s2=new Shirt(false,'L',"Light Blue",2,3.100f);
		Shirt s3=new Shirt(true,'S',"Yellow",4,3.250f);
		Shirt s4=new Shirt(true,'M',"Dark Blue",3,1.500f);	
		Shirt s5=new Shirt(true,'M',"Blue",5,2.000f);
		Shirt s6=new Shirt(false,'X',"Rose",4,2.060f);
		
		ArrayList<Shirt>s=new ArrayList<>();
		
		s.add(s1);
		s.add(s2);
		s.add(s3);
		s.add(s4);
		s.add(s5);
		s.add(s6);
		
		
		float totalPrice = 0;

		for (int i = 0; i < s.size(); i++) {
			totalPrice += s.get(i).getPrice(); 
		}	
		
		System.out.println("Total Price: "+totalPrice);
		System.out.println();
		
		s.forEach(y -> {
			if (y.getisFullSleeve()==true) {
				System.out.println("Color: " + y.getColor() + ", Size: " + y.getSizeCode() + ", Price: " + y.getPrice());
			}
		});
		
		System.out.println("===================");
		s.forEach(x->{
			if(x.getisFullSleeve()==true) {
				System.out.println(x);
			}
		});
		
		System.out.println("===================");
		
		
		System.out.println();
		System.out.println("Last character of color (using forEach):");
		s.forEach(shirt -> {
			String color = shirt.getColor();
			
			char lastChar = color.charAt(color.length() - 1);
			System.out.println("Color: " + color + " → Last char: " + lastChar);
		});
		
		
		System.out.println();
		System.out.println("Last character of color (using for loop):");
		for (int i = 0; i < s.size(); i++) {
			String color = s.get(i).getColor();
			char lastChar = color.charAt(color.length() - 1);
			System.out.println("Color: " + color + " → Last char: " + lastChar);
		}
		
		
		String max1 = s.get(0).getColor();
		for(int i=0; i<s.size(); i++) {
			if(s.get(i).getColor().length()>max1.length()) {
				max1=s.get(i).getColor();
				}
		}
		System.out.println(max1);
			
		
		for(int i=0; i<s.size(); i++) {
			char ch=s.get(i).getColor().charAt(s.get(i).getColor().length()-1);
			System.out.println(ch);
		}
		
		String max5=s.get(0).getColor();
		
		for(Shirt i: s) {
			if(i.getColor().length()>max5.length()) {
				max5=i.getColor();
				
			}
		}
		System.out.println(max5);
		
		
		
		float total=0;
		
		for(Shirt t: s) {
			total += t.getPrice();
				
			
		}
		System.out.println(total);
		
		float total1=0;
		
		for(int i=0; i<s.size(); i++) {
			total1 += s.get(i).getPrice();
			}
		System.out.println(total1);
		
		
		
		
		
		System.out.println("======================");
		
		s.forEach(x->{
			if(x.getColor().length()%2==0) {
				System.out.println(x.getColor());
			}
		});
		
		System.out.println("=======================");
		
		for(Shirt x: s) {
			if(x.getColor().length()%2==0) {
				System.out.println(x.getColor());
			}
		}
		
		for (Shirt x : s) {
		    if (x.getisFullSleeve()==true) {
		        float discount = x.getPrice() * 5.0f/100;
		        x.setPrice(x.getPrice() - discount);
		    }
		    System.out.println(x);
		}



	}
}
