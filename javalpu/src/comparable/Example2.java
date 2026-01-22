package comparable;
import java.util.*;
//------------------COMPARABLE---------------
public class Example2 {
	public static void main(String[] args) {
		ArrayList<Employee> a = new ArrayList<>();
		a.add(new Employee(101, "renu"));
		a.add(new Employee(102, "dinga"));
		a.add(new Employee(103, "renu"));
		for(Employee e : a) {
			System.out.println(e);
		}
		
		System.out.println("--After sorting--");
		Collections.sort(a);
		for(Employee e : a) {
			System.out.println(e);
		}
	}

}

class Employee implements Comparable<Employee>{
	int id;
	String name;
	Employee(int id, String name){
		this.id = id;
		this.name = name;
	}
	public String toString() {
		return id + " " + name;
	}
	 
	public int compareTo(Employee e) {
		return this.name.compareTo(e.name);
	}
}