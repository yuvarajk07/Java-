package ForLoop2;

public class Array2 {
	
	public static void main(String[] args) {
		
		int[]num= new int[5];
		int max=0;
//		int total=0;
		
		num[0]=10;
		num[1]=20;
		num[2]=55;
		num[4]=60;
		num[3]=59;
		
		for(int i=0; i<num.length; i++) {
			
			if (num[i]>num[0]) {
				
//				count++;
//				total +=num[i];	
				max=num[i];
				
			}
		}
			
//			System.out.println("Count : "+count);
//			System.out.println("Total : "+total);
			System.out.println("Max : "+max);
		
	}

}
