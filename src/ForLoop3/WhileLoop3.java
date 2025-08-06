package ForLoop3;

public class WhileLoop3 {
	public static void main(String[] args) {
		int num=141;
		int temp=num;
		int rev=0;
		
		while(num>0) {
			rev=rev*10+num%10;
			num=num/10;
		}
		if(rev==temp) {
			System.out.println("Palindrom");
		}
		else {
			System.out.println("Not palindrom");
		}
	}

}
