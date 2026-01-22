package inheritance;

public class Employee extends Person2{
	int eid;
	String role;
	

 Employee(String name, String address, int eid, String role) {
		// TODO Auto-generated constructor stub
	 super(name, address);
		this.eid = eid;
		this.role = role;
	}

}
