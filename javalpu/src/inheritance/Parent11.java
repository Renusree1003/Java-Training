package inheritance;

public class Parent11 {
	int a = 90;
	void demo() {
		System.out.println("from parent demo..");
	}

}
class Child11 extends Parent11{
	public static void main(String[] args) {
		Child11 c = new Child11();
		System.out.println(c.a);
		c.demo();
	}
	
}