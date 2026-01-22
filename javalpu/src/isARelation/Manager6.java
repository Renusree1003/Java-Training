package isARelation;

public class Manager6 extends Employee6{
	String department;
	double bonus;
	Manager6(String name, int age, int empid, String department, double bonus){
		super(name, age, empid);
		this.department = department;
		this.bonus = bonus;
	}
	public static void main(String[] args) {
		Manager6 m  = new Manager6("renu", 20, 101, "CSE", 2000);
		System.out.println(m.name);
		System.out.println(m.age);
		System.out.println(m.empid);
		System.out.println(m.department);
		System.out.println(m.bonus);
	}

}
