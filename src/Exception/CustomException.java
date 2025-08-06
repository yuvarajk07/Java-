package Exception;

public class CustomException {
	

	public static void main(String[] args) {
		int age=17;
		try {
			if(age>=18) {
				System.out.println("Eligible");
			}
			else {
				throw new AgeException("Not Eligible");
			}
		}
		catch(AgeException a1) {
			System.out.println(a1.getMessage());
		}
	
	}

}

class AgeException extends Exception {
	public AgeException (String a) {
		super (a);
	}
}

