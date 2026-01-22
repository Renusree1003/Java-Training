package inheritance;

public class Driver {
public static void main(String[] args) {
	Employee e = new Employee("renu", "hyd", 101, "student");
	Person2 p = e;  //upcasted person 
	
	
	Employee e1 = (Employee)p;//downcasting 
	System.out.println(e1.name);
	System.out.println(e1.address);
	System.out.println(e1.eid);
	System.out.println(e1.role);
}

}
