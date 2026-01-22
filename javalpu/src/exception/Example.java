package exception;

public class Example {
	public static void main(String[] args) {
		//try catch with handling
		System.out.println("hiiii");
		try {
		System.out.println(10/0);
		}
		catch (ArithmeticException e) {
			System.out.println("handled");
			System.out.println(e.getMessage());
		}
		System.out.println("hello");
	}
		
		//try catch without exception
//		System.out.println("hiiii");
//		try {
//		System.out.println(10/0);
//		}
//		catch (NullPointerException e) {
//			System.out.println("handled");
//			System.out.println(e.getMessage());
//		}
//		System.out.println("hello");
//	}
		
		//using parent exception
//		System.out.println("hiiii");
//		try {
//		System.out.println(10/0);
//		}
//		catch (Exception e) {
//			System.out.println("handled");
//			System.out.println(e.getMessage());
//		}
//		System.out.println("hello");
//	}
		
		//with parent throwable
//		System.out.println("hiiii");
//		try {
//		System.out.println(10/0);
//		}
//		catch (Throwable e) {
//			System.out.println("handled");
//			System.out.println(e.getMessage());
//		}
//		System.out.println("hello");
//	}

}
