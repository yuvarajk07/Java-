package ForLoop2;

public class StringBulk {
	
	public static void main(String[] args) {
		
		String[] letters= {"Yuvaraj","Kumar","Lokesh","Paari","Parthi","Vishal"};
		
		
		
		for(int i=0; i<letters.length; i++) {
			
			
			
			if(letters[i].length()%2==0) {
				
		
			
			System.out.println("Even Letter :"+letters[i]);
			
			
			}
			
		
		}
	}

}
