package abstraction;

public class Driver {
	public static void main(String[] args) {
		CalciVers1 c1 = new CalciVers1();
		System.out.println("add: " + c1.add(5, 9));
		System.out.println("sub: " + c1.sub(20, 9));
		System.out.println("mul: " + c1.mul(6, 3));
		System.out.println("power: " + c1.power(3, 5));
		
		
		CalciVers2 c2 = new CalciVers2();
		System.out.println("add: " + c2.add(7, 6));
		System.out.println("sub: " + c2.sub(9, 2));
		System.out.println("mul: " + c2.mul(4, 6));
		System.out.println("square: " + c2.square(7));
	}

}
