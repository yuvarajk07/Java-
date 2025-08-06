package ForLoop3;

public class EvenNumber7 {
	
	public static void main(String[] args) {
		int[] nums= {5,2,3,4,6,1};
		
		for(int i=0; i<nums.length; i++) {
			for(int j=i+1; j<nums.length; j++) {
				
				if(nums[i]+nums[j]==7) {
					
					System.out.println(nums[i]+","+nums[j]);
				}
			}
			
		}
		
	}

}
