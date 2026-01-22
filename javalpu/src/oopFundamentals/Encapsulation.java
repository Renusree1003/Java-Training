package oopFundamentals;

public class Encapsulation {
	
		private int price;
		
	
	public void setPrice(int price) {
		if(price>0) {
			this.price = price;
		} else {
			System.out.println("Invalid");
		}
	}
	public int getPrice() {
		return price;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Encapsulation b = new Encapsulation();
		
		b.setPrice(20);
		System.out.println(b.getPrice());

	}
	

}
