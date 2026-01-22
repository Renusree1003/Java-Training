package interface1;

public class Driver {
	public static void main(String[] args) {
		CalciVers1 c1 = new CalciVers1();
		System.out.println("add: " + c1.add(6, 9));
		System.out.println("sub: " + c1.sub(9, 3));
		System.out.println("power: " + c1.power(4, 2));
		
		CalciVers2 c2 = new CalciVers2();
		System.out.println("square: " + c2.square(4));
	}

}
