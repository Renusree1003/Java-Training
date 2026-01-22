package isARelation;

public class SalaryEmployee extends Employee{
	int basicSalary;
	int hra;
	int da;
	SalaryEmployee(int eid, String name, int basicSalary, int hra, int da){
		super(eid, name);
		this.basicSalary = basicSalary;
		this.hra = hra;
		this.da = da;
	}
	int salary() {
		return (basicSalary + hra + da);
	}
	public static void main(String[] args) {
		SalaryEmployee e = new SalaryEmployee(101, "renu", 10000, 5000, 2000);
		System.out.println(e.eid);
		System.out.println(e.name);
		System.out.println(e.salary());
	}

}
