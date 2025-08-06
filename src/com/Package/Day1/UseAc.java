package com.Package.Day1;

public class UseAc {
	
	public static void main (String []args) {
		
		BeamAc m=new BeamAc();
		m.brand="LG";
		m.color="White";
		m.Capacity="1.5 Tons";
		m.cooling="5 Kilowatts";
		m.price=1000;
		m.tax=20;	
		m.taxPrice=m.price*m.tax/100;
		m.netPrice=m.price+m.taxPrice;
		
		System.out.println("Brand= "+m.brand+", Capacity= "+m.Capacity+"Cooling Power= "+m.cooling +"price= "+m.netPrice+"Tax= "+m.tax+"Color= "+m.color+"Tax Price= "+m.taxPrice+"Net Price= "+m.netPrice);
	
		BeamAc c=new BeamAc();
		c.brand="Samsug";
		c.color="White";
		c.Capacity="1 Tons";
		c.cooling="10 Kilowatts";
		c.price=1000;
		c.tax=20;
		
		c.taxPrice=c.price*c.tax/100;
		c.netPrice=c.price+c.taxPrice;
		
		System.out.println("Brand= "+c.brand+", Capacity= "+c.Capacity+", Cooling Power= "+c.cooling +", price= "+c.netPrice+", Tax= "+c.tax+", Color= "+c.color+", Tax Price= "+c.taxPrice+", Net Price= "+c.netPrice);
	
	
	
	
	}
}
