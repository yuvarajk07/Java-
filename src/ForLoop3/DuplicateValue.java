package ForLoop3;

public class DuplicateValue {
	
	public static void main(String[] args) {
		String a="bannana";
		char[] a1=a.toCharArray();
		
		for(int i=0; i<a1.length; i++) {
			int count=0;
			
			for(int j=i+1; j<a1.length; j++)  {
				if(a1[i]==a1[j]) {
					count++;
					a1[j]='#';
				}
				
			}
			if(count>0 && a1[i]!='#') {
				System.out.println(a1[i]);
			}
			
		}
		
		}

}

