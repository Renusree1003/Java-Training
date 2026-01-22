package week1;

public class que5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double wdays = 30;
		double att = 30;
		String s = (att >= 25 && att <= 30) ? "Eligible" : "Not eligible";
		double p = att / wdays * 100;
		
		System.out.println(s);
		System.out.println(p);

	}

}
