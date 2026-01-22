package polymorphism1;

public class Grocery extends Product{
	Grocery(int price){
		super(price);
	}
	double cPrice() {
		return price - (price*0.5);
	}
	public static void main(String[] args) {
		Product p;
		p = new Electronics(2000);
		System.out.println(p.cPrice());
		p = new Clothing(5000);
		System.out.println(p.cPrice());
		p = new Grocery(1000);
		System.out.println(p.cPrice());
	}

}
