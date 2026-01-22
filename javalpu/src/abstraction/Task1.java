package abstraction;

public class Task1 {
	public static void main(String[] args) {
		
	
	Shape circle = new Circle(4);
	Shape rectangle = new Rectangle(3, 4);
	System.out.println("Area of circle:" + circle.calculateArea());
	System.out.println("perimeter of circle:" + circle.calculatePerimeter());
	System.out.println("area of rectangle:"+rectangle.calculateArea());
	System.out.println("perimeter of rectangle:"+rectangle.calculatePerimeter());
	}

}

abstract class Shape{
	abstract double calculateArea();
	abstract double calculatePerimeter();
}
class Circle extends Shape{
	private double radius;
	Circle(double radius){
		this.radius = radius;
	}
	double calculateArea() {
		return 3.14 * radius * radius;
	}
	double calculatePerimeter() {
		return 2 * 3.14 * radius;
	}
}

class Rectangle extends Shape{
	private double length;
	private double width;
	Rectangle(double length, double width){
		this.length = length;
		this.width = width;
	}
	double calculateArea() {
		return length * width;
	}
	double calculatePerimeter() {
		return 2 * (length + width);
	}
}
