package ForLoop3;

public class DuplicateValue1 {
	public static void main(String[] args) {
		String a="java is a fun and java is a program";
		String[] a1=a.split(" ");
		//char[] a1=a.toCharArray();
		
		for(int i=0; i<a1.length; i++) {
			int count=0;
			
			for(int j=i+1; j<a1.length; j++)  {
				if(a1[i].equalsIgnoreCase(a1[j])) {
					count++;
					a1[j]="#";
				}
				
			}
			if(count>=0 && a1[i]!="#") {
				System.out.print(a1[i]+" ");
			}
			
		}
		
		}

}
