package queue;
import java.util.*;
public class Example {
	public static void main(String[] args) {
		Queue q1 = new LinkedList();
		q1.add(30);
		q1.add(80);
		q1.add(90);
		q1.add(50);
		q1.offer(70);
		System.out.println(q1);
		System.out.println(q1.poll()); //retrieves and removes the first element
		System.out.println(q1.peek()); //retrieves the head element
		System.out.println(q1.element());//retrieves the head element
		System.out.println(q1.contains(80));//checks if the element is present or not 
		System.out.println(q1);
	}

}
