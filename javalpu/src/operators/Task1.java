package operators;

public class Task1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks = 40;
		int attendence = 90;
		boolean Eligible = marks >= 40 && attendence >= 75;
		System.out.println(Eligible);
		String E = marks >= 40 && attendence >= 75 ? "pass" : "fali";
		System.out.println(E);
		int s = marks >= 40 && attendence >= 75 ? marks+=5 : marks;
		System.out.println(s);
		
		
		
	}

}
