package abstraction;

public class Task5 {
	public static void main(String[] args) {

        Employee e1 = new FullTimeEmployee(101, "renu", 20000);
        Employee e2 = new PartTimeEmployee(102, "dinga", 80, 500);

        System.out.println(e1.getEmployeeDetails());
        System.out.println(e2.getEmployeeDetails());
    }

}

abstract class Employee {

    public int id;
    public String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    abstract double calculateSalary();

    abstract String getEmployeeDetails();
}

class FullTimeEmployee extends Employee {

    private double monthlySalary;

    FullTimeEmployee(int id, String name, double monthlySalary) {
        super(id, name);
        this.monthlySalary = monthlySalary;
    }

    
    double calculateSalary() {
        return monthlySalary;
    }

    
    String getEmployeeDetails() {
        return "ID:" + id +" Name: " + name +" Salary: " + calculateSalary();
    }
}

class PartTimeEmployee extends Employee {

    private int hoursWorked;
    private double hourlyRate;

    PartTimeEmployee(int id, String name, int hoursWorked, double hourlyRate) {
        super(id, name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    
    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }

    
    String getEmployeeDetails() {
        return "ID: " + id +" Name: " + name +" Salary: " + calculateSalary();
    }
}


