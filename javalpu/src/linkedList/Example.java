package linkedList;
import java.util.*;
public class Example {
	public static void main(String[] args) {
		LinkedList l = new LinkedList();
		//using add method
		l.add(20);
		l.add(30);
		l.add("hii");
		l.add(40);
		l.add(50);
		l.add(3, 90);   ///using list add method
		System.out.println(l);
		//l.remove(3);      //using remove method
		System.out.println(l);
		
		LinkedList l1 = new LinkedList();
		l1.add(80);
		l1.add(60);
		l1.add(40);
		l1.add("byee");
		//using AddAll method
		//l.addAll(l1);
		//l.removeAll(l1); ///using removeAll method
		l1.addAll(3, l);///using list addAll method
		l.retainAll(l1); //using retailAll method
	
		System.out.println(l);
		//System.out.println(l1);
		System.out.println(l);
	}

}
