package arrayList;
import java.util.ArrayList;
public class Example2 {
	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		al.add(50);
		al.add("haiii");
		al.add(true);
		al.add("byee");
		System.out.println(al);
		
		ArrayList a2 = new ArrayList();
		a2.add(true);
		a2.add(null);
		a2.add(79);
		
		//to remove--> to remove element at certain index
		al.remove(3);
		System.out.println(al);
		
		//removes all collection
//		al.removeAll(al);
//		System.out.println(al);
		
		//retains all the collection
		a2.retainAll(al);
		System.out.println(a2);
		
		al.removeAll(a2);
		System.out.println(al);
		
		
		ArrayList a3 = new ArrayList();
		a3.add(10);
		a3.add(20);
		a3.add(30);
		ArrayList a4 = new ArrayList();
		a4.add(20);
		a4.add(30);
		//removes all the common elements from the a3
//		a3.removeAll(a4);
//		System.out.println(a3);
		
		//prints the common elements from a3
		a3.retainAll(a4);
		System.out.println(a3);
		
	}

}
