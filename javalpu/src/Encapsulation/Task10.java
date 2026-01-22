package Encapsulation;

public class Task10 {
	private String name;
	private int rolln;
	public void setStudent(String name, int rolln) {
		this.name = name;
		this.rolln = rolln;
	}
	public  String getName() {
		return name;	
	}
	
	public int getrolln() {
		return rolln;
	}
	public static void main(String[] args) {
		Task10 s = new Task10();
		s.setStudent("renu", 6);
		System.out.println(s.getName());
		System.out.println(s.getrolln());
	}

}
