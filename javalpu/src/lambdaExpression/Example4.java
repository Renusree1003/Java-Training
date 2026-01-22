package lambdaExpression;
import java.util.*;
public class Example4 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("renu", "kavya", "dinga", "dingu", "neha");
		list.replaceAll(a -> a.toUpperCase()); //converts all the elements to upper case
		System.out.println(list);
		
		//if the length is 4 print the same . if length > 4 print the first 3 char
//		list.replaceAll(s -> {
//			if(s.length() == 4) {
//				return s;
//			} else if(s.length() > 4){
//				
//				return s.substring(0, 3);
//			} else {
//				return s;
//			}
//		});
//		System.out.println(list);
		
		//replace char A with *  
		list.replaceAll(s -> s.replace("A", "*"));
		System.out.println(list);
		
	}

}
