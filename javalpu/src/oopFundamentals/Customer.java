package oopFundamentals;

public class Customer {
	int cid;
	String cname;
	String caddress;
	Customer(int cid){
		this.cid = cid;
	}
	Customer(int cid, String cname){
		//this.cid = cid;
		this(cid);
		this.cname = cname;
	}
	Customer(int cid, String cname, String caddress){
		//this.cid = cid;
		//this.cname = cname;
		this(cid, cname);
		this.caddress = caddress;
	}
	public static void main(String[] args) {
		Customer c1 = new Customer(100, "renu", "hyd");
		//Customer c2 = new Customer(101, "renu");
		//Customer c3 = new Customer(102, "renu", "hyd");
		//System.out.println(c2.cid);
		System.out.println(c1.cname);
		System.out.println(c1.caddress);
	}

}
