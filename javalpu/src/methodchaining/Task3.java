package methodchaining;

public class Task3 {
	private String brand;
	private int price;
	private String color;
	private int waranty;

	public String getBrand() {
		return brand;
	}

	public Task3 setBrand(String brand) {
		this.brand = brand;
		return this;
	}

	public int getPrice() {
		return price;
	}

	public Task3 setPrice(int price) {
		this.price = price;
		return this;
	}

	public String getColor() {
		return color;
	}

	public Task3 setColor(String color) {
		this.color = color;
		return this;
	}

	public int getWaranty() {
		return waranty;
	}

	public Task3 setWaranty(int waranty) {
		this.waranty = waranty;
		return this;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(new Task3().setBrand("Samsung").setPrice(20000).setColor("blue").setWaranty(2));

	}
	public String toString() {
		return "Brand: " + brand + "Price: " + price + "Color:" + color + "Waranty: " + waranty;
	}

}
