package Function;

public class UseCollege {
	public static void main(String[] args) {

		College c1 = new College();
		c1.name = "Yuvaraj";
		c1.grade = 'B';
		c1.fee = 50000;
		c1.loation = "Chennai";

		College c2 = new College();
		c2.name = "Logesh";
		c2.grade = 'C';
		c2.fee = 30000;
		c2.loation = "Chengalpattu";

		College c3 = new College();
		c3.name = "Murali";
		c3.grade = 'B';
		c3.fee = 32000;
		c3.loation = "Tambaram";

		College c4 = new College();
		c4.name = "Kannamma";
		c4.grade = 'A';
		c4.fee = 35000;
		c4.loation = "Thiruchi";

		College[] clgs = { c1, c2, c3, c4 };
		
		System.out.println(c1.getMax(clgs));
	    for (int i = 0; i < clgs.length; i++) {
            clgs[i].grad(clgs[i]);
        }

	}
}

class College {

	String name;
	char grade;
	int fee;
	String loation;

	public int getMax(College[] a) {
		int max = a[0].fee;
		for (int i = 0; i < a.length; i++) {
			if (a[i].fee > max) {
				max = a[i].fee;
			}
		}
		return max;
	}
	
    // Method to apply 5% discount if student is Grade A
    public void grad(College a) {
        if (a.grade == 'A') {
            int discount = a.fee * 5 / 100;
            int total = a.fee - discount;
            System.out.println(a.name + " is Grade A. Discounted Fee: " + total);
        }
    }
    

}
