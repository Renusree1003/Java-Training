package lambdaExpression;
import java.util.*;
import java.util.function.Function;
import java.util.function.Supplier;
public class Example6 {

	String name;
	//static method
	public static void square(int a) {
		System.out.println(a * a);
	}
	//non static method
	void display(int s) {
		System.out.println(s);
	}
	Example6(){
		System.out.println("hello from constructor");
	}
	Example6(String name){
		System.out.println(name);
	}
	
	public static void main(String[] args) {
		List<Integer> l = new ArrayList(Arrays.asList(20, 30, 50));
//		l.forEach(x -> System.out.println(x));
//		l.forEach(x -> square(x));
		l.forEach(Example6::square); //syntax for the method ref --> way to call static method
		//create object to call the non static method
		Example6 e = new Example6();
		l.forEach(e::display);
		
		//creating obj for no arg constructor
		Supplier<Example6> s = Example6::new;
		s.get();
		
		//for parameterized constructor
		Function<String, Example6> f=Example6::new;
		f.apply("dingaa");
			
	}
	
}	




