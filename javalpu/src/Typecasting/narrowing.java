package Typecasting;

public class narrowing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double d = 89.00;
		//int a = d;
		int a = (int) d;
		System.out.println(a);
		
		
		long o = 9800;
		short s = (short) o;
		System.out.println(s);
		
		
		int c = 100;
		char c1 = (char) c;
		System.out.println(c1);
		
		float f = 25.6f;
		byte b = (byte) f;
		int g = (int) f;
		System.out.println(b);
		System.out.println(g);

	}
	

}
