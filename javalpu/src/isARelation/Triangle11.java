package isARelation;

public class Triangle11 extends Shape11{
	int base;
	int height;
	Triangle11(int base, int height){
		this.base = base;
		this.height = height;
	}
	double area() {
		return 0.5*base*height;
	}
	public static void main(String[] args) {
		Shape11 s;
		
		s = new Circle11(2);
		System.out.println("area of circle: " + s.area());
		
		s = new Rectangle11(4, 9);
		System.out.println("area of rectangle: " + s.area());
		
		s = new Triangle11(6,8);
		System.out.println("area of triangle : "  + s.area());
	}

}


