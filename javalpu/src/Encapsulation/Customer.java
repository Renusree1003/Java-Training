package Encapsulation;
//method returning object reference
public class Customer {
	int id;
	String name;
	Customer(int id, String name){
		this.id = id;
		this.name = name;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Customer c = returnn();
		System.out.println(c.id);
		System.out.println(c.name);

	}
	public static Customer returnn() {
		Customer c = new Customer(1011, "renu");
		return c;
		
	}

}
