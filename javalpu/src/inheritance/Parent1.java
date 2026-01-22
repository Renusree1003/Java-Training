package inheritance;
//inheritance w.r.t static members
public class Parent1 {
	static int a = 20;
	static void demo() {
		System.out.println("from parent demo");
	}
	static {
		System.out.println("from initializer");
	}

}

 class Child extends Parent1{
	 static {
		 System.out.println("from child");
	 } 
	public static void main(String[] args) {
		System.out.println(a);
		demo();
	}
}
