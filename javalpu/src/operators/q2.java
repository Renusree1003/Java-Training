package operators;

public class q2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double bill = 5000;
		int n = 5;
		double gst = 0.18 * bill;
		System.out.println(gst);
		double amount = bill + gst;
		double ap = amount/n;
		System.out.println(ap);

	}

}
