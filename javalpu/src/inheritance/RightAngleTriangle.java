package inheritance;

public class RightAngleTriangle extends Triangle{
	
	public static void main(String[] args) {
		RightAngleTriangle r = new RightAngleTriangle();
		System.out.println(r.type);
		System.out.println(r.base);
		System.out.println(r.height);
		r.display();
	}

}
