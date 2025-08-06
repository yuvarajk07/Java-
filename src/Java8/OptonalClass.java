package Java8;

import java.util.Optional;

@SuppressWarnings("serial")
public class OptonalClass extends Exception{
	public static void main(String[] args) {
		String a=null;
		String b="Yuva";
		
		//Optional<String> a1=Optional.of(a);
		Optional<String> b1=Optional.of(b);
		//System.out.println(a1);
		System.out.println(b1);
		
		
		Optional<String> a2=Optional.ofNullable(a);
		System.out.println(a2);
		Optional<String> b2=Optional.ofNullable(b);
		System.out.println(b2);
		
		boolean a3=a2.isPresent();
		System.out.println(a3);
		boolean b3=b2.isPresent();
		System.out.println(b3);
		
		
		
		
		String a4=a2.orElse("Python");
		System.out.println(a4);
		String a5=b2.orElse("Python");
		System.out.println(a5);
		//String a6=a2.orElseThrow();
		//System.out.println(a6);
	}

}
