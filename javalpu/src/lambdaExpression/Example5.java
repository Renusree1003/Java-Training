package lambdaExpression;
import java.util.*;
public class Example5 {
	public static void main(String[] args) {
		List<Student> l = new ArrayList<>();
		l.add(new Student(101, "renu", 90));
		l.add(new Student(102, "dinga", 85));
		l.add(new Student(103, "kavya", 97));
		l.add(new Student(104, "dingu", 70));
		
		//sort based on marks
		l.sort((s1, s2) -> s1.marks - s2.marks);
		//System.out.println(l);
		for(Student s : l) {
			System.out.println(s);
		}
	}

}

class Student{
	int id;
	String name;
	int marks;
	Student(int id, String name, int marks){
		this.id = id;
		this.name = name;
		this.marks = marks;
	}
	public String toString() {
		return id + " " + name + " " + marks;
	}
}