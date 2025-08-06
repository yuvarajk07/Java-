package ForLoop3;

import java.util.Arrays;

public class SortArray {
	
	    public static void main(String[] args) {
	        int[] numbers = {3, 1, 5, 2, 4};

	        Arrays.sort(numbers);  

	        for (int num : numbers) {
	            System.out.print(num + " ");
	        }
	    }
	


}
