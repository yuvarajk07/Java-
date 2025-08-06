package Zoho;

public class Fist_Question {

		public boolean zoho(String s) {
			int i=0;
			int j= s.length()-1;
			while(i<=j) {
				if(s.charAt(i)==s.charAt(j)) {
					i++;
					j--;
					
				}
				else return help(s,i+1,j) || help(s,i,j-1);
				
			}
			return true;
		}
		public boolean help(String s, int i, int j) {
			while(i<=j) {
				if(s.charAt(i)==s.charAt(j)) {
					i++;
					j--;
					
				}
				else return false;
			}
			return true;
		}
	public static void main(String[] args) {
		Fist_Question a=new Fist_Question();
		System.out.println(a.zoho("yuauay"));
		//System.out.println(a.help("raj", 5, 10));
	}

}
