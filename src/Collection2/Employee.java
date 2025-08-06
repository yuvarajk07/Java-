package Collection2;

public class Employee {
	  private String name;
	    private int id;
	    private String role;
	    private int salary;
	    private float experience;
	    private boolean gender;
		public Employee(String name, int id, String role, int salary, float experience, boolean gender) {
			super();
			this.name = name;
			this.id = id;
			this.role = role;
			this.salary = salary;
			this.experience = experience;
			this.gender = gender;
		}
		@Override
		public String toString() {
			return "Employee [name=" + name + ", id=" + id + ", role=" + role + ", salary=" + salary + ", experience="
					+ experience + ", gender=" + gender + "]";
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getRole() {
			return role;
		}
		public void setRole(String role) {
			this.role = role;
		}
		public int getSalary() {
			return salary;
		}
		public void setSalary(int salary) {
			this.salary = salary;
		}
		public float getExperience() {
			return experience;
		}
		public void setExperience(float experience) {
			this.experience = experience;
		}
		public boolean isGender() {
			return gender;
		}
		public void setGender(boolean gender) {
			this.gender = gender;
		}
	    
	    

}
