package Exception;

public class MultipleCatch {
	public static void main(String[] args) {
		
	
	String[] a= {"java","python","Js","Yuva"};
	try {
		char b=a[3].charAt(4);
	}
	catch(NullPointerException e1) {
		System.out.println(e1.getMessage());
		e1.printStackTrace();
	}
	catch(ArrayIndexOutOfBoundsException e2) {
		System.out.println(e2.getMessage());
		e2.printStackTrace();
	}
	catch(StringIndexOutOfBoundsException e3) {
		System.out.println(e3.getMessage());
		e3.printStackTrace();
	}
	}
}
