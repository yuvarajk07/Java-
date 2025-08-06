package Collection2;

import java.util.HashMap;

public class UseEmployee {
	public static void main(String[] args) {
		Employee emp1=new Employee("Yuvaraj",1638,"Developer",30000,2.5f,true);
		Employee emp2=new Employee("Murali",1637,"Testing",70000,4.5f,true);
		Employee emp3=new Employee("Raji",1636,"Engineer",80000,5.5f,false);
		Employee emp4=new Employee("KarthikRaja",1635,"Developer",40000,6.5f,true);
		Employee emp5=new Employee("Moni",1634,"Backend Developer",50000,4.5f,false);
		
		HashMap<Integer,Employee> yuva=new HashMap<>();
		yuva.put(emp1.getId(), emp1);
		yuva.put(emp2.getId(), emp2);
		yuva.put(emp3.getId(), emp3);
		yuva.put(emp4.getId(), emp4);
		yuva.put(emp5.getId(), emp5);
			
		
		
		
		 
		
		System.out.println();
		
		System.out.println(yuva);
		
		
		
		for(Employee m: yuva.values()) {
			System.out.println(m);
		}
		
		for(Integer y: yuva.keySet()) {
			System.out.println(y+""+yuva.get(y));
		}
		System.out.println();
		
		 for (Employee emp : yuva.values()) {
	            if (emp.getSalary() >= 30000 && emp.getSalary() <= 50000) {
	                System.out.println("Name: " + emp.getName() + ", ID: " + emp.getId() + ", Salary: ₹" + emp.getSalary());
	            }
	        }
		 yuva.forEach((id, emp) -> {
			    if (emp.getSalary() >= 30000 && emp.getSalary() <= 50000) {
			        System.out.println("Name: " + emp.getName() + ", ID: " + emp.getId() + ", Salary: ₹" + emp.getSalary());
			    }
			});
		 
		 System.out.println();
		 
		 Employee max = emp1;

		 for (Employee x : yuva.values()) {
		     if (x.getSalary() > max.getSalary()) {
		         max = x;
		     }
		 }

		 System.out.println("Employee with max salary:");
		 System.out.println("Name: " + max.getName() + ", Salary: " + max.getSalary());
		 System.out.println();
		 
		 Employee max1 = emp1; 

		 for (Integer key : yuva.keySet()) {
		     Employee current = yuva.get(key);
		     if (current.getSalary() > max1.getSalary()) {
		         max1 = current;
		     }
		 }

		 System.out.println("Employee with max salary:");
		 System.out.println("Name: " + max1.getName() + ", Salary: " + max1.getSalary());
		 
		 System.out.println();
		 System.out.println("String Large Name: ");
		 
		 Employee large=emp1;
		 
		 for(Employee x: yuva.values()) {
			 if(x.getName().length() >large.getName().length()) {
				 large=x;
			 }
		 }
		 System.out.println(large);
		 System.out.println();
		 System.out.println("Keyset() value: ");
		 
		 Employee large1=emp1;
		 
		 for(Integer x: yuva.keySet()) {
			 if(yuva.get(x).getName().length() > large1.getName().length()) {
				 large1=yuva.get(x);
			 }
		 }
		 System.out.println(large1);
		 
	}
	
	

}




