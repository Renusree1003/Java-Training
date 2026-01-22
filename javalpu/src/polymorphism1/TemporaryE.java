package polymorphism1;

public class TemporaryE extends Employee{
	int hours;
	int perHour;
	TemporaryE(int hours, int perHour){
		this.hours = hours;
		this.perHour = perHour;
	}
	double salary() {
		return hours*perHour;
	}
	public static void main(String[] args) {
		Employee e1 = new Employee();
		Employee e2 = new Employee();
		e1 = new PermanentE(2000, 4000);
		e2 = new TemporaryE(2, 2000);
		System.out.println(e1.salary());
		System.out.println(e2.salary());
	}

}
