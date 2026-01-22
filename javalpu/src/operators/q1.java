package operators;

public class q1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks = 40;
		int income = 300000;
		String c = "Sports quota";
		String c1 = "NCC Certificate";
		
		String e = marks >= 85 && income <= 300000 && (c == "Sports quota" || c1 == "NCC Certificate") ? "eligible" : "not eligible";
		System.out.println(e);

	}

}
