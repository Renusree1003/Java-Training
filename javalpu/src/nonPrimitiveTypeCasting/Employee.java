package nonPrimitiveTypeCasting;

public class Employee extends Person{
	int eid;
	String role;

	public Employee(String name, String address, int eid, String role) {
		// TODO Auto-generated constructor stub
		super(name, address);
		this.eid = eid;
		this.role = role;
	}

}
