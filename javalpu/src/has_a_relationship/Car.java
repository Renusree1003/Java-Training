 package has_a_relationship;

public class Car {
	private String brand;
//	private int price;
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	} 
	Car(int price){
		this.price = price;
	}
//storing engine ref inside car as a property
	
	 Engine e = new Engine("petrol");
	//getter method to return engine reference
	public Engine getEngine() {
		return e;
	}
	
	private int price; 

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}
	
	Tyre[] t = {new Tyre("mrf"), new Tyre("abc"), new Tyre("def"), new Tyre("ghi")};
	public Tyre[] getTyre() {
		return t;
	}
	
}
