package ForLoop1;

public class LowerCase {
	
	public static void main(String[] args) {
		
		String a="OneSoFt";
		int count=0;
		for (int i=0; i<a.length(); i++) {
			if (a.charAt(i)>='a' && a.charAt(i)<='z') {
				System.out.println(a.charAt(i));
				count=count+1;
			}
		}
	}

}
