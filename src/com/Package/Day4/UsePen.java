package com.Package.Day4;

public class UsePen {
	
	public static void main(String[] args) {
		
		String[] a=args[0].split(",");
		
		//a= {pen,black,5.5,20,1}
		
		Pen b=new Pen();
		
		b.name=a[0];
		b.color=a[1];
		b.weight=Float.parseFloat(a[2]);
		b.price=Integer.parseInt(a[3]);
		b.tax=Integer.parseInt(a[4]);
		
		int netPrice=b.price+b.tax/100;
		
		
		System.out.println("Name: "+b.name);
		System.out.println("Color: "+b.color);
		System.out.println("Weight: "+b.weight);
		System.out.println(("Price: "+b.price));
		System.out.println("Tax: "+b.tax);
		System.out.println("Net Price: "+netPrice);
		
			
	}
	
}


class Pen{
	
	
	String name;
	String color;
	float weight;
	int price;
	int tax;

	
		
}
