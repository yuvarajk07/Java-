package com.Package.Day1;

public class UseMarker {
	
	public static void main (String []args) {
		
		BeanMarker m=new BeanMarker();
		m.name="Pant";
		m.price=1000;
		m.tax=20;
		m.color="Blue";
		m.taxPrice=m.price*m.tax/100;
		m.netPrice=m.price+m.taxPrice;
		
		
		
		System.out.println("Name= "+m.name+", Price= "+m.price+", Tax= "+m.tax+", Color= "+m.color+", Tax Price="+m.taxPrice+", Net Price= "+m.netPrice);
		
		
		
		BeanMarker a=new BeanMarker();
		a.name="Shirt";
		a.price=600;
		a.tax=20;
		a.color="Blue";
		a.taxPrice=a.price*a.tax/100;
		a.netPrice=a.price+a.taxPrice;
		
		System.out.println("Name= "+a.name+", Price= "+a.price+", Tax= "+a.tax+", Color= "+a.color+", Tax Price="+a.taxPrice+", Net Price= "+a.netPrice);
		
		
		BeanMarker s=new BeanMarker();
		s.name="Shoe";
		s.price=2000;
		s.tax=20;
		s.color="Blue";
		s.taxPrice=s.price*s.tax/100;
		s.netPrice=s.price+s.taxPrice;
		
		System.out.println("Name= "+s.name+", Price= "+s.price+", Tax= "+s.tax+", Color= "+s.color+", Tax Price="+s.taxPrice+", Net Price= "+s.netPrice);
		
		
		
				
	}

}
