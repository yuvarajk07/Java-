package Collection2;

import java.util.HashMap;

public class HashMap1 {
	public static void main(String[] args) {
		
		HashMap<Integer, String> yuva = new HashMap<>();
		yuva.put(1, "Yuva");
		yuva.put(2, "Lokesh"); 
		yuva.put(3, "Kumar");   

		
		yuva.forEach((x, y) -> System.out.println(x + " -> " + y));
		
		System.out.println("==================================");
		
		yuva.keySet().forEach(x -> System.out.println("Key: " + x));
		System.out.println("==================================");
		
		yuva.keySet().forEach(x -> System.out.println(x+" -> "+yuva.get(x)));
		
		System.out.println("==================================");
		
		String longest=yuva.get(1);
		
		for(String x:yuva.values()) {
			if(longest.length()< x.length()) {
				longest=x;
				
			}
		}
		System.out.println(longest);
		
		
		System.out.println("====================================");
		String longs=yuva.get(1);
		for(Integer y: yuva.keySet()) {
			if(yuva.get(y).length()>longs.length()) {
				longs=yuva.get(y);
			}
		}
		System.out.println(longs);
		
		 System.out.println("===================================");
		 System.out.println("ForLoop*********ForLoop");
		
		 
		 
		 
		 System.out.println("===================================");
		 System.out.println("Even length strings:");
	        for (String val : yuva.values()) {
	            if (val.length() % 2 == 0) {
	                System.out.println(val + " (Length: " + val.length() + ")");
	            }
	        }
	     System.out.println("===================================");
	     System.out.println("Odd length Strings:");
	     for (String vals : yuva.values()) {
	    	 if (vals.length() % 2!=0 ) {
	    		    System.out.println(vals + " (Length: "+ vals.length() + ")");
	    		 
	    	 }
	     }
	     
	     System.out.println("==================================");
	     System.out.println("Even length strings:");
	        for (Integer key : yuva.keySet()) {
	            String value = yuva.get(key);
	            if (value.length() % 2 == 0) {
	                System.out.println(key + " -> " + value + " (Length: " + value.length() + ")");
	            }
	        }
	     System.out.println("===================================");
	     
	     yuva.keySet().forEach(x->{
	    	 if(yuva.get(x).length()%2==0) {
	    		 System.out.println(yuva.get(x).length());
	    	 }
	     });
	     
	        
	     System.out.println("==================================");
	        System.out.println("Odd length strings:");
	        for (Integer key : yuva.keySet()) {
	            String value = yuva.get(key);
	            if (value.length() % 2 != 0) {
	                System.out.println(key + " -> " + value + " (Length: " + value.length() + ")");
	            }
	        }
	        System.out.println("===================================");
	        yuva.values().forEach(x -> {
	            System.out.println(x.charAt(x.length() - 1));
	        });

		
		
	}
}
