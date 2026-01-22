package Arrays;

public class Task31 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double[] salary = {2000, 3000, 5000};
		for(int i = 0; i < salary.length; i++) {
			salary[i] = salary[i] + (salary[i] * 0.10);
		}
		for(double s : salary) {
		System.out.println(s);
		}

	}

}
