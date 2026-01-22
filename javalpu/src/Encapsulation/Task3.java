package Encapsulation;

public class Task3 {
	private int salary;
	
	public void setSalary(int salary) {
		if(salary > 0) {
			this.salary = salary;
		} else {
			System.out.println("Salary cannot be negative");
		}
	}
	public int getSalary() {
		return salary;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Task3 s = new Task3();
		s.setSalary(10000);
		System.out.println(s.getSalary());
		 

	}

}
