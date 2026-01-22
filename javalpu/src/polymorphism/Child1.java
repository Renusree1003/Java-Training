package polymorphism;

public class Child1 extends Parent1{
	static int a = 20;
	String name = "child";
	
	public static void main(String[] args) {
		Child1 c1 = new Child1();
		c1.display();
		
	}
		void display() {
		System.out.println(a);
		System.out.println(super.a);
		System.out.println(name);
		System.out.println(super.name);
		 
	}

}
