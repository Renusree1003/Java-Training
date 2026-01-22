package week1;

public class que7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int price = 250;
		int age = 10;
		double disc = (age >= 12 && age<= 60) ? price -= 0.3 * price : price;
		
		System.out.println(disc);
		

	}

}
