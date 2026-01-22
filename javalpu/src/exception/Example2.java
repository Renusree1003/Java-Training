package exception;
import java.util.Scanner;
public class Example2 {
	public static void main(String[] args) {
		try {
			System.out.println(10/0);
		}
		catch(ArithmeticException e){
			System.out.println("handled in catch 1");
		}
//		catch(Exception e) {   -----------------should write parent exception at the end only--------------------
//			System.out.println("handled in exception");
//		}
		catch(NullPointerException n) {
			System.out.println("handled in catch 2");
		}
		
		catch(Exception e) {
			System.out.println("handled in exception");
		}
		System.out.println("byee ");
	}

}
