package has_a_relationship;

public class Car2 {

	private int price;

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}
	
	Car2(int price){
		this.price = price;
	}
	
	Tyre[] tyres;
	public void create() {
		if(tyres == null) {
			/////tyres[0] = new Tyre2("MRF"); 
		}
	}

}
