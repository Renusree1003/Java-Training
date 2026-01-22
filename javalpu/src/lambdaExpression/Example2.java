package lambdaExpression;
import java.util.*;
//asList();
public class Example2 {
	public static void main(String[] args) {
		List<Integer> l = Arrays.asList(10, 20, 30, 80, 60, 50);
//		for(Integer i : l) {
//			System.out.println(i);
//		}
		
		//iteration using lambda expression
		l.forEach(n -> System.out.println(n));
		
		//to sort
		//Collections.sort(l, (a, b) -> a.compareTo(b));
		//Collections.sort(l, (a, b) -> a-b); //ascending
//		Collections.sort(l, (a, b) -> b-a); //descending 
//		System.out.println(l);
		
		//making even more shorter using ref 
		l.sort((a, b) -> a-b);
		System.out.println(l);
	}

}
