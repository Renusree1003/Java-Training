package arrayList;

import java.util.ArrayList;
import java.util.*;
public class Example4 {
	public static void main(String[] args) {
		ArrayList a = new ArrayList();
		a.add(10);
		a.add(30);
		a.add(50);
		a.add(70);
		//Iterator i = a.iterator();
//		System.out.println(i.next());
//		System.out.println(i.next());
//		System.out.println(i.next());
//		System.out.println(i.next());
//		System.out.println(i.next()); 
		
		//---if next element presents hasnext() prints true;
//		while(i.hasNext()) {
//			System.out.println(i.next());
//		}	
		
		ListIterator l = a.listIterator();
		while(l.hasNext()) {
			System.out.println(l.next());
		}
		//to travel backwards first we need to traverse forward
		System.out.println("***********");
		while(l.hasPrevious()) {
			System.out.println(l.previous());
		}
		System.out.println("********************");
		
		
		//directly traversing from certain index
		ListIterator l1 = a.listIterator(2);
		while(l1.hasPrevious()) {
		System.out.println(l1.previous());
		}
	}
}
