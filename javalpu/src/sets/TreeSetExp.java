//sort the tree set by price if prices are same then sort by type
package sets;
import java.util.*;
public class TreeSetExp {
	public static void main(String[] args) {
		TreeSet<Biryani> t = new TreeSet<>(new SortBy());
		t.add(new Biryani(101, "chicken biryani", 200));
		t.add(new Biryani(102, "mutton biryani", 300));
		t.add(new Biryani(102, "egg biryani", 200));
		t.add(new Biryani(104, "fish biryani", 250));
		
		
		//Collections.sort(t);
		for(Biryani b : t) {
			System.out.println(b);
		}
		
		System.out.println("************");
		TreeSet<Biryani> T = new TreeSet<>(new SortById());// sort by id
		T.add(new Biryani(101, "chicken biryani", 200));
		T.add(new Biryani(102, "mutton biryani", 300));
		T.add(new Biryani(102, "egg biryani", 200));
		T.add(new Biryani(104, "fish biryani", 250));
		for(Biryani c : T) {
			System.out.println(c);
		}
		
	}

}
class Biryani{
	int id;
	String type;
	int price;
	Biryani(int id, String type, int price){
		this.id = id;
		this.type = type;
		this.price = price;
	}
	public String toString() {
		return id + " " + type + " " + price;
	}
}

class SortBy implements Comparator<Biryani>{
	public int compare(Biryani b1, Biryani b2) {
		int r = b1.price - b2.price;
		if(r == 0) {
			return b1.type.compareTo(b2.type);
		}
		return r;
	}
}

class SortById implements Comparator<Biryani>{
	public int compare(Biryani b1, Biryani b2) {
		return b1.id- b2.id;
	}
}