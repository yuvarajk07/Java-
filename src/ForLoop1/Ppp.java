package ForLoop1;

public class Ppp {
	public static void main(String[] args) {
		
		int n=0;
		int n1=1;
		
		for (int i=1; i<=5; i++) {
			int n3 = n+n1;
			System.out.println(n);
			n=n1;
			n1=n3;
		}
	}

}
