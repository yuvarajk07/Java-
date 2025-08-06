package ForLoop3;

public class Count {
	public static void main(String[] args) {
		
	
	
	int[] nums= {1,2,2,3,4,4};
	
	for(int i=0; i<nums.length; i++) {
		int counts=0;
		for(int j=i+1; j<nums.length; j++) {
			if(nums[i]==nums[j]) {
				counts++;
				nums[j]='#';
				
			}
		}
		
		if(counts>0 && nums[i]!='#') {
			System.out.println(nums[i]);
		}
	
	}
	
	
	
	}

}
