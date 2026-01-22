package Methods;
import java.util.Scanner;
public class Task11 {
	static void Emp(String name) {
		System.out.println(name);
	}
	static int salary(int salary) {
		return salary;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter employee details");
		String name = sc.nextLine();
		int salary = sc.nextInt();
		System.out.println("Employee name " + name);
		
		System.out.println("salary: " + salary);
		
		Emp(name);
		salary(salary);

	}

}
