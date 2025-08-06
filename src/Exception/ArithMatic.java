package Exception;

public class ArithMatic {
	public static void main(String[] args) {
		
		int a=10;
		int b=20;
		int c=a/b;
		System.out.println(c);
		
		//ArithmeticException
		
		try {
			
		
		int d=10/0;
		
		}
		catch(ArithmeticException am) {
			System.out.println(am.getMessage());
			am.printStackTrace();
			
		}
		//NumberFormatException
		
		String str = "abc";

		        try {
		            int num = Integer.parseInt(str);
		            System.out.println(num);
		        } catch (NumberFormatException e) {
		            System.out.println(e.getMessage());
		            e.printStackTrace();
		        }
		        
		//NullPointer Exception
		      
		 String str1 = null;
		        try {
		            System.out.println(str1.length());
		        } catch (NullPointerException e1) {
		            System.out.println(e1.getMessage());
		            e1.printStackTrace();
		        }
		//IndexOut of BoundsExpetion
		        //Array
		        
		        int[] nums = {1, 2, 3};

		        try {
		            System.out.println(nums[5]);
		        } catch (ArrayIndexOutOfBoundsException e2) {
		            System.out.println( e2.getMessage());
		            e2.printStackTrace();
		        }
		        //String
		        
		        String a3="aiengni";
		        try {
		        	char a4=a3.charAt(8);
		        } catch (StringIndexOutOfBoundsException e3) {
		        	System.out.println(e3.getMessage());
		        	e3.printStackTrace();
		        }
		        
		        
		    }

}
