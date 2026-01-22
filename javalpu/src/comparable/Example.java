package comparable;
import java.util.*;
public class Example {
	public static void main(String[] args) {
		ArrayList<Chocolate> c = new ArrayList<>();
		c.add(new Chocolate(101, "dairy milk", 20));
		c.add(new Chocolate(102, "kit kat", 120));
		c.add(new Chocolate(104, "oreo", 100));
		c.add(new Chocolate(107, "milky bar", 80));
		c.add(new Chocolate(105, "munch", 60));
		
		System.out.println("-------before sorting-----");
		for(Chocolate c1 : c) {
			System.out.println(c1);
		}
		System.out.println("----After sorting-------");
		Collections.sort(c);
		for(Chocolate c1 : c) {
			System.out.println(c1);
		}
	}

}

class Chocolate implements Comparable<Chocolate>{
	int id;
	String name;
	int price;
	Chocolate(int id, String name, int price){
		this.id = id;
		this.name = name;
		this.price = price;
	}
	public String toString() {
		return id + " " + name + " " + price;
	}
	
	public int compareTo(Chocolate c1) {
		return this.price - c1.price;
	}
}