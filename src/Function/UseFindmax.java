package Function;

public class UseFindmax {

	public static void main(String[] args) {
		int[] nums = { 3, 4, 5, 6, 3, 6, 10 };
		String[] names= {"yuva","lokesh", "murali", "kumar"};

		Findmax f = new Findmax();
		System.out.println(f.getMax(nums));
		System.out.println(f.getMin(nums));
		System.out.println(f.strMax(names));
		System.out.println();
		System.out.println(f.vowels("abcdefg"));
	}
}

class Findmax {

	public int getMax(int[] a) {
		int max = a[0];
		for (int i = 0; i < a.length; i++) {
			if (a[i] > max) {
				max = a[i];
			}
		}
		return max;
	}
	public int getMin(int[] a) {
		int max = a[0];
		for (int i = 0; i < a.length; i++) {
			if (a[i] < max) {
				max = a[i];
			}
		}
		return max;
	}
	public String strMax(String[] a) {
		String max = a[0];
		for (int i = 0; i < a.length; i++) {
			if (a[i].length() > max.length()) {
				max = a[i];
			}
		}
		return max;
	}
	
	public int vowels(String b) {
		int count=0;
		for (int i = 0; i < b.length(); i++) {
			char vowel=b.charAt(i);
			if (vowel=='a' || vowel=='e' || vowel=='i' || vowel=='o' || vowel=='u') {
				
				count++;
			}
		}
		return count;
	}
	
	public void possitive(int a) {
		if(a>0) {
			return ;
		}
	}
	
}
