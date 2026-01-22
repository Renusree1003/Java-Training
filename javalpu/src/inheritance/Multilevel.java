package inheritance;

public class Multilevel {
	String type = "Triangle";

}
 class Triangle1 extends Multilevel{
	int base = 40;
	int height = 30;
	
	
	void display() {
		
		System.out.println(0.5 * base * height);
	}

}
 class RightAngleTriangle1 extends Triangle1{
		
	 	public static void main(String[] args) {
			RightAngleTriangle r = new RightAngleTriangle();
			System.out.println(r.type);
			System.out.println(r.base);
			System.out.println(r.height);
			r.display();
		}

	}


