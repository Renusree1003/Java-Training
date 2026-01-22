package streams;
import java.util.*;
public class Example {
	public static void main(String[] args) {
		//arrays dont have streams
		//to print the odd int using streams
//		int[] arr = {10,25,30,43,50};
//		Arrays.stream(arr).filter(x -> x % 2 == 1).forEach(System.out::println);
		
		//to print the numbers which divides by 3 & 5
		//List<Integer> l = new ArrayList(Arrays.asList(10, 30, 54, 87, 90));
		//l.stream().filter(x -> x % 3 == 0 && x % 5 == 0).forEach(System.out::println);
		//print the square of odd numbers
		//l.stream().filter(x -> x % 2 != 0).forEach(x -> System.out.println(x*x));
		
		List<String> list = Arrays.asList("Dinga", "Tinga", "Dingi", "Renu", "Amrutha", "abc");
		//print the elements starts with a
		//list.stream().filter(x -> x.startsWith("A")).forEach(System.out::println);
		//to uppercase
		//list.stream().map(x -> x.toUpperCase()).forEach(System.out::println);
		//to lowercase
		//list.stream().map(x -> x.toLowerCase()).forEach(System.out::println);
		//print the strings whose lentgth is > 3
		list.stream().filter(x -> x.length() > 3).forEach(System.out::println);
		
		
	
	}
}
