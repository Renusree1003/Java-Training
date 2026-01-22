package Encapsulation;

public class Marker {
	private int price;
	private String color;
	
	public Marker setPrice(int price) {
		this.price= price;
		return this;
		}
	public Marker setColor(String color) {
		this.color = color;
		return this;
	}
	
	public int getPrice() {
		return price;
	}
	public String getColor() {
		return color;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Marker m = new Marker(); 
		int l = m.setPrice(100).getPrice();
		System.out.println(l);
		String s = new Marker().setPrice(100).setColor("Red").getColor();
		System.out.println(s);
		System.out.println(new Marker().setPrice(100).setColor("Red").getPrice());
		
	}

}
