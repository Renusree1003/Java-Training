package polymorphism1;

public class Clothing extends Product{
	Clothing(int price){
		super(price);
	}
	double cPrice() {
		return price - (price*0.2);
	}

}
