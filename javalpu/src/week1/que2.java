package week1;

public class que2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double price = 5000;
		boolean premium = false;
		
		String disa = (price > 3000 || premium) ? "Discount applied" : "Discount not applied";
		
		double disc = (price > 3000 || premium) ? price -= price * 0.20 : price;
		
		
		System.out.println(disa);
		System.out.println(disc);
	}

}
