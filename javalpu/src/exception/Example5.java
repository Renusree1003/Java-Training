package exception;
//----------------nested try catch---------
public class Example5 {
	public static void main(String[] args) {
		System.out.println("hiii");
		try {
			try {
				System.out.println(10/0);
			}
			catch(ArithmeticException e) {
				System.out.println("handled");
			}
			finally {
				System.out.println("from inner final");
			}
		}
		finally {
			System.out.println("from outer final");
			
		}
		System.out.println("byeee");
	}

}
