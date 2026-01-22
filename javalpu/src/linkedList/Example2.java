package linkedList;
import java.util.*;
import java.util.Scanner;
public class Example2 {
	public static void main(String[] args) {
		LinkedList<Employee> l = new LinkedList<>();
		l.add(new Employee(101, "renu"));
		l.add(new Employee(102, "neha"));
		l.add(new Employee(103, "dingaa"));
		l.add(new Employee(104, "dingii"));
		
		Scanner sc = new Scanner(System.in);
		int eid=sc.nextInt();
		boolean found = false;
		ListIterator i = l.listIterator();
		while(i.hasNext()) {
			Employee e = (Employee)i.next();
			if(eid == e.id) {
				i.remove();
				System.out.println("removed: " + e);
				System.out.println("remaining: " + l);
				found = true;
				break;
				
			
			} if (!found){
				System.out.println("employee does not exists"); 
			}
		}
		
	}

}

class Employee{
	int id;
	String name;
	Employee(int id, String name){
		this.id = id;
		this.name = name;
	}
	public String toString() {
		return id + "," + name;
	}
}