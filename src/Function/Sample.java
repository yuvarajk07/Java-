package Function;

public class Sample {
	public static void main(String[] args) {
		String[] yuva= {"yuva","lokesh","parthi","sanjay"};
		
		Beansample b=new Beansample();
		b.table();
		System.out.println();
		b.tables(3);
		System.out.println();
		b.name(yuva);
		System.out.println();
		System.out.println(b.max());
	}
	

}

class Beansample {
	public void table() {
		int a=2;
		for (int i=1; i<=20; i++) {
			System.out.println(a+" X "+i+" = "+(a*i));
		}
		
	}
	public void tables(int a) {
		for(int i=1; i<=20; i++) {
			System.out.println(a+" x "+i+" = "+(a*i));
			
		}
	}
	public void name(String[] a) {
		
		for(int i=0; i<a.length; i++) {
			char name=a[i].charAt(a[i].length()-1);
			System.out.println(name);
		}
	}
    public String max() {
    	String[] a= {"yuva","lokesh","parthi","sanjay"};
        String maxStr = a[0];

        for (int i = 1; i < a.length; i++) {
            if (a[i].length() > maxStr.length()) {
                maxStr = a[i];
            }
        }

        return  maxStr;
    }
}