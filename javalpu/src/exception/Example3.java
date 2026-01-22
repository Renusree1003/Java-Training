package exception;
//try catch finally
public class Example3 {
	public static void main(String[] args) {
		System.out.println("hii");
		try {
			System.out.println(10/0);
		}
		catch(ArithmeticException e){
			System.out.println("handled..");
		}
		catch(NullPointerException e) {
			System.out.println("handled in 2");
		}
		finally {
			System.out.println("from finally");
		}
		System.out.println("byee");
		
	}

}
