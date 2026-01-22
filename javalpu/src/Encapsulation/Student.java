package Encapsulation;
//method accepting
public class Student {
	int id;
	String name;
	public  Student(int id, String name) {
		this.id = id;
		this.name = name;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s = new Student(101, "renu");
		accept(s);

	}
	public static void accept(Student s1) {
		System.out.println(s1.id);
		System.out.println(s1.name);
	}

}
