package ForLoop1;

public class NonVowelCount {
	
	
	    public static void main(String[] args) {
	        String str = "Yuvaraj";
	        String vowels = "aeiouAEIOU";
	        String output = "";
	        
	        int count = 0;

	        for (char i : str.toCharArray()) {
	            if (vowels.indexOf(i) == -1) {
	                output = output + i;
	                if (i != ' ') {
	                  
	                    count++;
	                }
	            }
	        }

	        System.out.println("Non vowels: " + output);
	        System.out.println("Letter count: " + count);
	    }
	}


