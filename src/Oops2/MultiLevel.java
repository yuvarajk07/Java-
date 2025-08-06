package Oops2;

public class MultiLevel {
    public static void main(String[] args) {
        Employee emp = new Employee("Yuvaraj", 101, "Capgiminy", "San Francisco", "Developer", 80000);
        System.out.println(emp);
    }
}


class SoftwareEngineer {
    private String name;
    private int id;

    public SoftwareEngineer(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String toString() {
        return "Name: " + name + ", ID: " + id + ", ";
    }
}


class Engineer extends SoftwareEngineer {
    private String companyName;
    private String location;

    public Engineer(String name, int id, String companyName, String location) {
        super(name, id);
        this.companyName = companyName;
        this.location = location;
    }

    public String toString() {
        return super.toString() + "Company: " + companyName + ", Location: " + location + ", ";
    }
}


class Employee extends Engineer {
    private String jobRole;
    private double salary;

    public Employee(String name, int id, String companyName, String location, String jobRole, double salary) {
        super(name, id, companyName, location);
        this.jobRole = jobRole;
        this.salary = salary;
    }

    public String toString() {
        return super.toString() + "Role: " + jobRole + ", Salary: $" + salary;
    }
}


