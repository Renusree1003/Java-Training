package lambdaExpression;
import java.util.*;
public class Exmple3 {
	public static void main(String[] args) {
//		HashMap<Integer, String> map = new HashMap<>();
//		map.put(101, "renu");
//		map.put(102, "dinga");
//		map.put(103, "dingi");
//		map.forEach((k, v) -> System.out.println(k + "," + v));
		
		List<Integer> list = new ArrayList(Arrays.asList(10, 39, 40, 15, 32, 25));
		list.add(11);
//		list.sort((a, b) -> a-b); //sorting using lambda
//		System.out.println(list);
		
		//using inbuilt method to remove
//		list.removeIf(a -> a % 2 == 0);
//		System.out.println(list);
		
		//replaces the elements in the list
//		list.replaceAll(a -> a * 2);
//		System.out.println(list);
		
		
		//replace all even numbers with zero
		list.replaceAll(a -> a % 2 == 0 ? 0 : a);
		System.out.println(list);
	}

}


