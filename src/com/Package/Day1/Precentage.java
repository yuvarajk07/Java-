package com.Package.Day1;

public class Precentage {
	
	public static void main (String []args) {
		
		int price = 50;
		int taxPercentage = 10;
		int taxPrice = price*taxPercentage/100;
		int netprice = price+taxPrice;
		
		System.out.println("Price= "+ price+", Tax= "+taxPercentage+", TaxPrice= "+taxPrice+", Net Price= "+ netprice);
		
	}

}
