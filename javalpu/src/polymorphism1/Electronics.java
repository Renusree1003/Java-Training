package polymorphism1;

public class Electronics extends Product{
	Electronics(int price){
		super(price);
	}
	double cPrice() {
		return price - (price * 0.10);
	}

}
