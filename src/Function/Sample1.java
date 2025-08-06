package Function;

public class Sample1 {
	public static void main(String[] args) {
		
		Sam s=new Sam();
		s.postive(5);
		System.out.println(s.isPalindrome());
		
		
		}
		
	}


class Sam {
	public void postive(int a) {
	
	if(a>0) {
		System.out.println("postive");
	}
	else {
		System.out.println("Negative");
	}
	}

	    public String isPalindrome() {
	        String a = "momm";
	        String a1 = "";
	        for (int i = a.length() - 1; i >= 0; i--) {
	            a1 = a1 + a.charAt(i);
	        }
	        if (a.equals(a1)) {
	            return "Palindrome";
	        } else {
	            return "Not Palindrome";
	        }
	    }
	 
	}

