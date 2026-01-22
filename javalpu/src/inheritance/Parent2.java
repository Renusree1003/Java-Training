package inheritance;

public class Parent2 {
	int a = 90;
	void demo() {
		System.out.println("from parent demo..");
	}

}
class Child2 extends Parent2{
	public static void main(String[] args) {
		Child2 c = new Child2();
		System.out.println(c.a);
		c.demo();
	}
	
}
