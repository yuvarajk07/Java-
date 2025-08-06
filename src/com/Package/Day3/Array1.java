package com.Package.Day3;

public class Array1 {
	public static void main(String[] args) {
		
	//array;
	
	String[] name= {"java","Phython","Js","Ms","Spring"};
	
	int a=name.length;
	String name1=name[0];
	String a1=name1.toUpperCase();
	String a2=name[0].concat(name[1]);
	int a3=a2.length();
	String a4=name[2].concat(name[3]);
	String a5= a4.concat(name[4]);
	int a6=a5.length();
	
	
	System.out.println(name);
	System.out.println(a);
	System.out.println(a1);
	System.out.println(a2);
	System.out.println(a3);
	System.out.println(a4);
	System.out.println(a5);
	System.out.println(a6);
	
	}

}
