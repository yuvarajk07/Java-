package com.Package.Day4;

public class ArgsTask {
	
	public static void main(String[] args) {
		
		String a=args[0];
		long b=Long.parseLong(args[1]);
		int c=Integer.parseInt(args[2]);
		float d=Float.parseFloat(args[3]);
		boolean e=Boolean.parseBoolean(args[4]);
		char f=args[5].charAt(0);
		
		
		System.out.println("Name     = "+a);
		System.out.println("Phone No = "+b);
		System.out.println("Age      = "+c);
		System.out.println("Weight   = "+d);
		System.out.println("Genter   = "+e);
		System.out.println("Intial   = "+f);
		
		
	}

}
