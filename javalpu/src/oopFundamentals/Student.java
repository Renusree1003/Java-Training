package oopFundamentals;

public class Student {
	int eid;
	String ename;
	Student(int eid, String ename){
		
	this.eid = eid;
	this.ename = ename;
	}
	public static void main(String[] args) {
		Student s = new Student(101, "renu");
		System.out.println(s.eid);
		System.out.println(s.ename);
	}
}
