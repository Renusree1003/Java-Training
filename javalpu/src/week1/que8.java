package week1;

public class que8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean user = true;
		boolean pass = true;
		boolean otp = true;
		
		boolean s = user && pass && otp;
		
		String l = s ? "Login success" : "failed";
		
		//System.out.println(s);
		System.out.println(l);

	}

}
