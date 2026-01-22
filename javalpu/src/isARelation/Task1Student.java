package isARelation;

public class Task1Student extends Task1Person{
	int rollno;
	int marks;
	Task1Student(String name, int age, int rollno, int marks){
		super(name, age);
		this.rollno = rollno;
		this.marks = marks;
	}
	public static void main(String[] args) {
		Task1Student s = new Task1Student("renu", 20, 05, 100) ;
			System.out.println(s.name);
			System.out.println(s.age);
			System.out.println(s.rollno);
			System.out.println(s.marks);

			
		
	}
	

}
