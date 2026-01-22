package inheritance;

public class Derived extends Base{
	static {
		System.out.println("child is loaded");
	}
	static void test() {
		System.out.println("from child test...");
	}
public static void main(String[] args) {
	//we call parent member
	//Base.demo(); 
	
	//we call child member
	//Derived.test();
	
	//calling both but child first then parent
	Derived.test();
	Base.demo();
}
}
  