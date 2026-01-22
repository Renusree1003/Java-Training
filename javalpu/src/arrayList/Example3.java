package arrayList;
import java.util.*;
public class Example3 {
	public static void main(String[] args) {
		ArrayList a1 = new ArrayList();
		a1.add(10);
		a1.add(30);
		a1.add("haii");
		a1.add(true);
		a1.add(99.9);
		System.out.println(a1);
		
		a1.add(new Student(101, "renu"));
		System.out.println(a1);
		Student s = new Student(102, "dinga");
		a1.add(s);
		System.out.println(a1);
		
	}

}

class Student{
	int id;
	String name;
	Student(int id, String name){
		this.id = id;
		this.name = name;
		
	
	}
	public String toString() {
		return id + "," + name;
	}
}
