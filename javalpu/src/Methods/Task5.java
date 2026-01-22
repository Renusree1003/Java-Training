package Methods;
import java.util.Scanner;
public class Task5 {
	static void amount(double a) {
		System.out.println(a);
	}
	
	static void amount(double b, double c) {
		double amount = c + b;
		System.out.println(amount);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double a = sc.nextDouble();
		amount(a);
		
		double b = sc.nextDouble();
		double c = sc.nextDouble();
		
		amount(b, c);
		
		
	}

}
