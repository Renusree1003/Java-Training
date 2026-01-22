package oopFundamentals;

public class Checkk {
	static int a = 10;
	static int b;
	static {
		System.out.println(a);
		System.out.println("from static 1");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("from main");

	}
	static { 
		System.out.println("from static 2");
	} 

}
