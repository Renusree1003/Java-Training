package map;
import java.util.*;
public class Example {
	public static void main(String[] args) {
		HashMap<String, String> h = new HashMap<>();
		h.put("101", "renu");
		h.put("101", "kavya");
		h.put("102", "neha");
		h.put(null, "abcc");
		h.put(null, "dinga");
		System.out.println(h);
	}

}
