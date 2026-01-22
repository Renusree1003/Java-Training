package operators;

public class Task9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int units = 200;
		boolean comm = true;
		int tax = 500;
		  
		boolean e  = units > 300 || comm;
		
		int bill = e ? units * 10 : 0;
		
		bill += tax;
		System.out.println(e);
		
		System.out.println(bill);
		
		

	}

}
