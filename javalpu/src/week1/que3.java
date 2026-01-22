package week1;

public class que3 {
	public static void main(String[] args) {
		int age = 20;
		int sal = 50000;
		int score = 800;
		
		String e = (age >= 21 && age <= 60) && sal >= 25000 && score >= 700 ? "eligible" : "not eligible";
		
		System.out.println(e);
	}
}
