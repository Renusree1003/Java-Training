package lambdaExpression;

public class Example {
	public static void main(String[] args) {
		//no arg with void
//		 Calci c = () -> System.out.println("hello lambda");
//		 c.add();
		
		//returning string type of data with no arg
//		Calci c1 = () -> "Hello from demo";
//		System.out.println(c1.demo());
		
		//1 arg with no return type
//		Calci c2 = (a) -> System.out.println(a);
//		c2.test(8);
		
		//1 arg and return type
		//to print number is even or odd;
//		Calci c = (a) -> {
//			if(a % 2 == 0) {
//				System.out.println("even");
//			} else {
//				System.out.println("odd");
//			}
//			return a;
//		};
//		c.test(7);
		
		//2 arg with no return type
//		Calci c = (a, b) -> System.out.println(a + b);
//		c.test(9, 5);
		
		Calci c = (a, b) -> {
			return a + b;
		};
		c.test(8, 5);
	}

}
		

interface Calci{
//	void add();
//	String demo();
//	void test(int a);
//	int test(int a);
//	void test(int a, int b);
	int test(int a, int b);
	
}