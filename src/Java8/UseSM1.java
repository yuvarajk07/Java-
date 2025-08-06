package Java8;

public class UseSM1 {
	public static void main(String[] args) {
		
		SM2 s=new SM2() ;
		
		s.getName();
		
		SM2.getAge();
		
	}

}

class SM1 {
	
	public void getName() {
		System.out.println("Java");
		
	}
	public static void getAge() {
		System.out.println("34");
	}
}

class SM2 extends SM1 {
	
	public void getName() {
		System.out.println("Python");
	}

}