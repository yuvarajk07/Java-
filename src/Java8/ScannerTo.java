package Java8;

import java.util.Scanner;

public class ScannerTo {
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("Enter the First Numebr:");
		
		int a=sc.nextInt();
		
		System.out.println("Enter the Second Number:");
		
		int b=sc.nextInt();
		
		int c=a+b;

		int d=a-b;
		int e=a*b;
	
		System.out.println("Your Total Number: "+c+"Dived the Number: "+d+"Muliplay the Number: "+e);
		
				
	}

}
