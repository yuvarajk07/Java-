package com.Package.Day2;

public class StringMethod3 {
	
	public static void main(String[] args) {
		
		String a="OneSoft";
		
	//indexOf();
		
		int a1=a.indexOf("S");
		int a2=a.indexOf("O");
		int a3=a.indexOf("Z");
		
		System.out.println("indexOf();");
		System.out.println("-------------");
		System.out.println(a1);
		System.out.println(a2);
		System.out.println(a3);
		System.out.println();
	
	
	//charAr();
	
		char b= a.charAt(3);
		char b1=a.charAt(0);
		
		
		System.out.println("charArt();");
		System.out.println("------------");
		System.out.println(b);
		System.out.println(b1);
		System.out.println();
		
		
	//substring();
		
		String c=a.substring(2,6);
		String c1=a.substring(3);
		
		System.out.println("substring();");
		System.out.println("-------------");
		System.out.println(c);
		System.out.println(c1);

}
}