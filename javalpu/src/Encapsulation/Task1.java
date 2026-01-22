package Encapsulation;

public class Task1 {
	private int marks;
	
	public void setMarks(int marks) {
		this.marks = marks;
	}
	public int getMarks() {
		return marks;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Task1 m = new Task1();
		m.setMarks(50);
		System.out.println(m.getMarks());
		

	}

}
