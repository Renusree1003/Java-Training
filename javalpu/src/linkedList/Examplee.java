package linkedList;
import java.util.*;
public class Examplee {
	public static void main(String[] args) {
		Vector<Customer> v = new Vector();
		v.add(new Customer(101, "renu", "hyd"));
		v.add(new Customer(102, "neha", "delhi"));
		v.add(new Customer(103, "dinga", "atp"));
		v.add(new Customer(104, "dingii", "mumbai"));
		v.add(new Customer(105, "dinguu", "blr"));
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter name: ");
		String cname = sc.nextLine();
		System.out.println("enter id: ");
		int cid = sc.nextInt();
		boolean found = false;
		ListIterator i = v.listIterator();
		while(i.hasNext()) {
			Customer c = (Customer)i.next();
			if(cname == c.name) {
				System.out.println("details: " + c);
				found = true;
				break;
			}
		}
		
		
	}

}

class Customer{
	int id;
	String name;
	String address;
	Customer(int id, String name, String address){
		this.id = id;
		this.name = name;
		this.address = address;
	}
	public String toString() {
		return id + " " + name + " " + address;
	}
}