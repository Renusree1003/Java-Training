package operators;

public class q4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int age = 30;
		boolean ns = false;
		boolean nd = false;
		int hs = 7;
		
		String e =(age >= 25 && !ns && !nd && hs >= 8) ? "premium applicable" : "not applicable";
		   
		System.out.println(e);

	}

}
