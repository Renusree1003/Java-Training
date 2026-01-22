package operators;

public class Task4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int pur = 25000;
		boolean pre = false;
		boolean firstTime = false;
		
		boolean disce = (pur > 2000 && pre) || !firstTime;
		
		double dis = disce ? pur * 0.40 : 0;
		pur -= dis;
		
		System.out.println(pur);

	}

}
