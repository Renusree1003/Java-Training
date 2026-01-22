package vector;
//print the customer details based on name, and delte the customer details based on id and print the remaining customers
import java.util.ListIterator;
import java.util.Scanner;
import java.util.Vector;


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
		boolean idfound = false;
		boolean namefound = false;
		ListIterator i = v.listIterator();
		while(i.hasNext()) {
			Customer c = (Customer)i.next();
			if(c.name.equals(cname)) {
				System.out.println("details: " + c);
				namefound = true;
				
			} if(cid == c.id) {
				i.remove();
				System.out.println("removed: " + c);
				System.out.println("remaining: " + v);
			}
		} 
		if(!namefound) {
			System.out.println("customer name not exists");
		} if(!idfound) {
			System.out.println("customer id not exists");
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