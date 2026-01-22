package inheritance;

public class Sub extends Super{
	static void demo1() {
		System.out.println("from child static");
	}
	
	void test1() {
		System.out.println("from child non static");
	}

}
