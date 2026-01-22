package stack;
import java.util.*;
public class Examplee {
	public static void main(String[] args) {
		Stack s = new Stack();
		s.push(10);
		s.push(20);
		s.push(30);
		s.push("renu");
		s.push(true);
		//System.out.println(s);
		
		s.pop();  //print and removes the top element
//		s.pop();
		System.out.println(s.pop());
		System.out.println(s);
		
		Object top = s.peek();  //prints the top element
		System.out.println(top);
		
		System.out.println(s.isEmpty());//checks if the stack is empty or not
		
		//search(30);
		System.out.println(s.search(30)); //returns the position of element from top
		
		
		
		
	}

}
