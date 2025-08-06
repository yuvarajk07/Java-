package Collection1;

import java.util.ArrayList;

public class Class1 {
	  public static void main(String[] args) {
	        ArrayList<Integer> numbers = new ArrayList<>();
	        numbers.add(10);
	        numbers.add(55);
	        numbers.add(32);
	        numbers.add(89);
	        numbers.add(21);

	        int max = numbers.get(0);

	        for (int num : numbers) {
	            if (num > max) {
	                max = num;
	            }
	        }

	        System.out.println("Maximum value: " + max);
	        
	        
	        for(int s: numbers) {
	        	
	        	if(s > max) {
	        		max=s;
	        		}
	        }
	        System.out.println(max);
	    }

}
