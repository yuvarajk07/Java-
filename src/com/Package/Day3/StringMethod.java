package com.Package.Day3;

public class StringMethod {
	
	public static void main(String[] args) {
		
		String a="Program";
	
		
		//charArray();
		
		char[]b=a.toCharArray();
		System.out.println("1) chatArray();");
		System.out.println("---------------");
		
		System.out.println(b[0]);
		System.out.println(b[b.length-1]);
		System.out.println(b.length);
		System.out.println();
		
		
		
		//split();
		
		String a1="Hello,World";
		String[]a2=a1.split(",");
		String[]a3=a.split("g");
		
		
		System.out.println("2) split();");
		System.out.println("-----------");
		
		System.out.println(a1);
		System.out.println(a2[0]);
		System.out.println(a3[0]);
		System.out.println(a2.length);
		System.out.println(a2[a2.length-1]);
		
		
		
		
		
		
				
	}

}
