package polymorphism;

public class Child extends Parent{
	static void demo() {
		System.out.println("From child demo");
	}
	public static void main(String[] args) {
		Child c = new Child();
		c.display();
	}
	void display() {
		demo();
		super.demo();
	}

} 
