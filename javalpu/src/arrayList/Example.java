package arrayList;
import java.util.ArrayList;
public class Example {
	public static void main(String[] args) {
		//creating non generic type of array list
		ArrayList al = new ArrayList();
		al.add(80);
		al.add(85.9);
		al.add("hii");
		al.add(true);
		al.add("byee");
		System.out.println(al);
		
		ArrayList al2 = new ArrayList();
		////////using collection methods-------
		//adding using add(object)
		al2.add(30);
		al2.add("start");
		//adding al collection in al2  addAll(collection)
		al2.addAll(al);
		System.out.println(al2);
		
		/////using list methods------------
		//adding by using index  add(int index, object)
		al.add(3, 95);
		System.out.println(al);
		
		
		//adding using index collection   addAll(int index, collection)
		al.addAll(2, al2);
		System.out.println(al);
	}

}
