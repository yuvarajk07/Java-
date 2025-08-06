package com.Package.Day1;

public class StringMethod {
	
	public static void main(String[] args) {
		
		//toUpperCase();
		
		String b="kathiravan";
		String b1=b.toUpperCase();
		String b2="yuvaraj".toUpperCase();
		
		System.out.println("toUpperCase();");
		System.out.println("---------------");
		System.out.println(b1);
		System.out.println(b2);
		System.out.println();
		
		//toLowerCase();
		
		String a=b2.toLowerCase();
		String a1="KATHIR".toLowerCase();
		
		System.out.println("toLowerCase();");
		System.out.println("---------------");
		System.out.println(a);
		System.out.println(a1);
		System.out.println();
		
		//concat();
		
		String c=a.concat(b);
		String c1=a.concat(" "+b);
		String c2="Kathir".concat(" "+b2);
		
		System.out.println("concat();");
		System.out.println("-----------");
		System.out.println(c);
		System.out.println(c1);
		System.out.println(c2);
		System.out.println();
		
		//length();
		
		int d=c.length();
		int d1="Yuvaraj".length();
		
		System.out.println("lengh();");
		System.out.println("----------");
		System.out.println(d);
		System.out.println(d1);
		System.out.println();
		
	}

}
