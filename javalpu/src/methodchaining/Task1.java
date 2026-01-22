package methodchaining;

public class Task1 {
	private String productName;
	private int price;
	private int discount;
	private int quantity;
	public String getProductName() {
		return productName;
	}
	public Task1 setProductName(String productName) {
		this.productName = productName;
		return this;
	}
	public int getPrice() {
		return price;
	}
	public Task1 setPrice(int price) {
		this.price = price;
		return this;
	}
	public int getDiscount() {
		return discount;
	}
	public Task1 setDiscount(int discount) {
		this.discount = discount;
		return this;
	}
	public int getQuantity() {
		return quantity;
	}
	public Task1 setQuantity(int quantity) {
		this.quantity = quantity;
		return this;
	}
	public static void main(String[] args) {
		//Task1 t = new Task1();
		System.out.println(new Task1().setProductName("laptop").setPrice(20000).setDiscount(2000).setQuantity(2));	
	}
	public String toString() {
		return "Product name: " + productName + "Price: " + price + "Discount: " + discount + "quantity: " + quantity;
	}
	

}
