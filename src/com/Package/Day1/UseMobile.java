package com.Package.Day1;

public class UseMobile {
	
	public static void main(String[] args) {
		
		BeanMobile n=new BeanMobile();
		n.name="MI";
		n.ram="12gb";
		n.rom="128gb";
		n.color="Black";
		n.price=30000;
		n.tax=10;
		n.taxPrice=n.price*n.tax/100;
		n.netPrice=n.price+n.taxPrice;
		
		System.out.println("The Mobile Name is: "+n.name);
		System.out.println("The Mobile Color is: "+n.price);
		System.out.println("Mobile Tax: "+n.tax);
		System.out.println("Mobile Tax Price: "+n.taxPrice);
		System.out.println("Mobile Net Price: "+n.netPrice);
		
		System.out.println("The Mobile Name is: "+n.name+",  The Mobile Color is; "+n.price+",  Mobile Tax: "+n.tax+",  Mobile Tax Price: "+n.taxPrice+",  Mobile Net Price: "+n.netPrice);
		
		System.out.println();
		
		
		BeanMobile m=new BeanMobile();
		m.name="Realme";
		m.ram="8gb";
		m.rom="128gb";
		m.color="Blue";
		m.price=35000;
		m.tax=9;
		m.taxPrice=m.price*m.tax/100;
		m.netPrice=m.price+m.taxPrice;
		
		System.out.println("The Mobile Name is: "+m.name);
		System.out.println("Mbile Ram is: "+m.ram);
		System.out.println("Mbile Rom is: "+m.rom);
		System.out.println("The Mobile Color is: "+m.price);
		System.out.println("Mobile Tax: "+m.tax);
		System.out.println("Mobile Tax Price: "+m.taxPrice);
		System.out.println("Mobile Net Price: "+m.netPrice);
		
		
		System.out.println("The Mobile Name is: "+m.name+",  The Mobile Color is; "+m.price+",  Mobile Tax: "+m.tax+",  Mobile Tax Price: "+m.taxPrice+",  Mobile Net Price: "+m.netPrice);
		System.out.println();
		
		BeanMobile a=new BeanMobile();
		a.name="POGO";
		a.ram="8gb";
		a.rom="128gb";
		a.color="Blue";
		a.price=35000;
		a.tax=8;
		a.taxPrice=a.price*a.tax/100;
		a.netPrice=a.price+a.taxPrice;
		
		System.out.println("The Mobile Name is: "+a.name);
		System.out.println("Mbile Ram is: "+a.ram);
		System.out.println("Mbilel Rom is: "+a.rom);
		System.out.println("The Mobile Color is: "+a.price);
		System.out.println("Mobile Tax: "+a.tax);
		System.out.println("Mobile Tax Price: "+a.taxPrice);
		System.out.println("Mobile Net Price: "+a.netPrice);
		
		
		System.out.println("The Mobile Name is: "+a.name+",  The Mobile Color is; "+a.price+",  Mobile Tax: "+a.tax+",  Mobile Tax Price: "+a.taxPrice+",  Mobile Net Price: "+a.netPrice);
		
	}

}