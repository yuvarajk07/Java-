package ForLoop1;

public class UpperCase {
	public static void main(String[] args) {
		
		String a="OneSoFt";
		for (int i=0; i<a.length(); i++) {
			if (a.charAt(i)>='A' && a.charAt(i)<='Z') {
				System.out.println(a.charAt(i));
			}
		}
	}

}
