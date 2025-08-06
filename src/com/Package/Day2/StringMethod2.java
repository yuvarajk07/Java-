package com.Package.Day2;

public class StringMethod2 {
	
	public static void main(String[] args) {
		
		String a="Yuvaraj";
		String b="Vishaal";
				
	// equals();
				
		boolean a1=a.equals("Yuvaraj");
		boolean a2=a.equals("YuvAraJ");
		boolean a3=a.equals("yuvaraj");
		boolean a4=a.equals("Y");
		
		System.out.println("equals();");
		System.out.println("----------");
		System.out.println(a1);
		System.out.println(a2);
		System.out.println(a3);
		System.out.println(a4);
		System.out.println();
		
		
	//equalsIgnoreCase();
		
		boolean b1=b.equalsIgnoreCase("Vishaal");
		boolean b2=b.equalsIgnoreCase("vishaal");
		boolean b3=b.equalsIgnoreCase("VISHDJEL");
		
		System.out.println("equalsIgnorecase();");
		System.out.println("--------------------");
		System.out.println(b1);
		System.out.println(b2);
		System.out.println(b3);
		System.out.println();
		
	//StarWith();
		
		boolean c1=a.startsWith("Y");
		boolean c2=a.startsWith("y");
		boolean c3=a.startsWith("Yu");
		boolean c4=a.startsWith("Yj");
		
		System.out.println("StartsWith();");
		System.out.println("--------------");
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
		System.out.println(c4);
		System.out.println();
		
		
	//endWith();
		
		boolean d1=a.endsWith("j");
		boolean d2=a.endsWith("aj");
		boolean d3=a.endsWith("J");
		boolean d4=a.endsWith("G");
		
		
		System.out.println("endWith();");
		System.out.println("------------");
		System.out.println(d1);
		System.out.println(d2);
		System.out.println(d3);
		System.out.println(d4);
		System.out.println();
		
		
	//contains();
		
		String name="YuvaRaj";
		boolean e1=name.contains("Y");
		boolean e2=name.contains("aR");
		boolean e3=name.contains("yu");
		
		System.out.println("contains();");
		System.out.println("------------");
		System.out.println(e1);
		System.out.println(e2);
		System.out.println(e3);
		
		System.out.println(a.length());
		
		

		
	}
	

}
