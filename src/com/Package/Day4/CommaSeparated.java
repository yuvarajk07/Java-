package com.Package.Day4;

public class CommaSeparated {
	
	public static void main(String[] args) {
		
		String [] a=args[0].split(",");
		
		//a=yuvaraj k 7812835192 true 83.5 23
		
		String b1=a[0];
		char b2=a[1].charAt(0);
		long b3=Long.parseLong(a[2]);
		boolean b4=Boolean.parseBoolean(a[3]);
		float b5=Float.parseFloat(a[4]);
		
		
		int b6=Integer.parseInt(a[5]);
		
		System.out.println("Name = "+b1);
		System.out.println("Intial = "+b2);
		System.out.println("Mobile = "+b3);
		System.out.println("Gender = "+b4);
		System.out.println("Weight ="+b5);
		System.out.println("Age = "+b6);
		
		
	
	}

}
