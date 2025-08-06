package ForLoop2;

public class UseEmployeeDetails {
	public static void main(String[] args) {

		EmployeeDetails emp1 = new EmployeeDetails();

		emp1.name = "Yuvaraj";
		emp1.id = 1638;
		emp1.dept = "Developer";
		emp1.age = 22;
		emp1.gender = true;
		emp1.phone = 7812835192l;
		emp1.salary = 30000;

		EmployeeDetails emp2 = new EmployeeDetails();

		emp2.name = "Lokesh";
		emp2.id = 1635;
		emp2.dept = "Testing";
		emp2.age = 20;
		emp2.gender = true;
		emp2.phone = 7812876192l;
		emp1.salary = 31000;

		EmployeeDetails emp3 = new EmployeeDetails();

		emp3.name = "Kannamma";
		emp3.id = 1639;
		emp3.dept = "Developer";
		emp3.age = 25;
		emp3.gender = false;
		emp3.phone = 7814535192l;
		emp1.salary = 40000;

		EmployeeDetails emp4 = new EmployeeDetails();

		emp4.name = "Moni";
		emp4.id = 1636;
		emp4.dept = "Coder";
		emp4.age = 23;
		emp4.gender = false;
		emp4.phone = 7812895192l;
		emp1.salary = 20000;

		EmployeeDetails[] employee = { emp1, emp2, emp3, emp4 };

		EmployeeDetails max = employee[0];

		for (int i = 0; i < employee.length; i++) {

			if (employee[i].gender == false) {

				System.out.println(
						employee[i].name + " " + employee[i].id + " " + employee[i].dept + " " + employee[i].age + " "
								+ employee[i].gender + " " + employee[i].phone + " " + employee[i].phone);

			}

		}

		for (int j = 0; j < employee.length; j++) {

			if (employee[j].age > 23) {

				System.out.println(
						employee[j].name + " " + employee[j].id + " " + employee[j].dept + " " + employee[j].age + " "
								+ employee[j].gender + " " + employee[j].phone + " " + employee[j].phone);
			}
		}

		System.out.println("$$$$$$$$$$$");

		for (int k = 0; k < employee.length; k++) {

			if (employee[k].dept.equals("Developer")) {

				System.out.println(
						employee[k].name + " " + employee[k].id + " " + employee[k].dept + " " + employee[k].age + " "
								+ employee[k].gender + " " + employee[k].phone + " " + employee[k].phone);

			}

		}
		System.out.println("-----------------");
		System.out.println();

		for (int a = 0; a < employee.length; a++) {

			if (employee[a].salary > max.salary) {

				max = employee[a];

				// System.out.println(employee[a].name+" "+employee[a].id+" "+employee[a].dept+"
				// "+employee[a].age+" "+employee[a].gender+" "+employee[a].phone+"
				// "+employee[a].phone);
			}
		}
		System.out.println(max.name + max.id + max.dept + max.age + max.gender + max.phone + max.salary);

	}

}
