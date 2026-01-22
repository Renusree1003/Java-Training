//create a employee class--> print the emp names whose sal is greater than 25000
package streams;
import java.util.*;
public class Example1 {
	public static void main(String[] args) {
		List<Employee> l = new ArrayList<>();
		l.add(new Employee(101, "renu", 80000));
		l.add(new Employee(102, "dinga", 73000));
		l.add(new Employee(103, "dingi", 20000));
		l.add(new Employee(104, "dingu", 12000));
		
		l.stream().filter(x -> x.getSal() > 25000).map(Employee::getEname).forEach(System.out::println); 
	
	}

}

class Employee{
	private int eid;
	private String ename;
	private int sal;
	Employee(int eid, String ename, int sal){
		this.eid = eid;
		this.ename = ename;
		this.sal = sal;
	}
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public int getSal() {
		return sal;
	}
	public void setSal(int sal) {
		this.sal = sal;
	}
}