package arrayList;
import java.util.*;
public class Generic {
	public static void main(String[] args) {
		ArrayList<Integer> a1 = new ArrayList<>();
		a1.add(30);
		a1.add(40);
		a1.add(10);
//		a1.addFirst(20);
//		a1.addLast(90);
		///-----for iteration we use for-each loop--------
		for(Integer i : a1) {
			System.out.println(i);
		}
		//System.out.println(a1);
//		System.out.println(a1.getFirst());
//		System.out.println(a1.getLast());
		
		
		ArrayList<String> a2 = new ArrayList<>();
		a2.add("red");
		a2.add("blue");
		a2.add("pink");
		a2.add("white");
		a2.add("green");
		for(String s : a2) {
		System.out.println(s);
		}
		
		ArrayList a = new ArrayList();
		a.add(30);
		a.add("haii");
		a.add(true);
		a.add("java");
		for(Object o : a) {
			System.out.println(o);
		}
	}
}

