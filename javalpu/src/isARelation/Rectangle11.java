package isARelation;

public class Rectangle11 extends Shape11{
	int length;
	int breadth;
	Rectangle11(int length, int breadth){
		this.length = length;
		this.breadth = breadth;
		
	}
	double area() {
		return length * breadth;
	}

}
