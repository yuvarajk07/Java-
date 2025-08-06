package ConditionSwitchCase;

public class Task1 {
	
	public static void main(String[] args) {
		
		int a=5;
		int b=3;
		String operation="sub";
		
		switch (operation) {
		
		case "add": System.out.println(a+b);
		break;
		case "sub": System.out.println(a-b);
		break;
		case "mult": System.out.println(a*b);
		break;
		case "div": System.out.println(a/b);
		break;
		default: System.out.println("No value");
		
		
		}
	}

}
