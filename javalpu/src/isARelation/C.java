package isARelation;

public class C extends B{
	int x = 30;
	
	void display() {
		System.out.println(x);
		System.out.println(super.x);
		System.out.println(((A)this).x);
	}
	
	public static void main(String[] args) {
		C c = new C();
		c.display();
		
	}

}
