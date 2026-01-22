package operators;

public class Task3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double rating = 4.5;
		double exp = 6;
		int sal = 2000;
		boolean discAction = false;
		
		boolean e = (rating > 4 || exp > 5) && !discAction;
		
		System.out.println(e);
		
		sal += e ? 200 : 0;
		System.out.println(sal);
	}

}
