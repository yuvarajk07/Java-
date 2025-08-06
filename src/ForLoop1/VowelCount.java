package ForLoop1;

public class VowelCount {
	
	
	
	    public static void main(String[] args) {
	        String input = "Java Programming";

	        System.out.println("Vowels in the string:");

	        for (int i = 0; i < input.length(); i++) {
	            char ch = input.charAt(i);

	            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
	                System.out.println(input.charAt(i));
	            }
	        }
	    }
	}

	    
	    
	


