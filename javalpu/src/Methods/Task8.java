package Methods;
import java.util.Scanner;
public class Task8 {
	
	static void Add(int a, int b) {
		System.out.println(a + b);
	}
	
	static void Add(int c, int d, int e) {
		System.out.println(c + d + e);
		
	}
	static double Add(double f, double g) {
		double res = f + g;
		System.out.println(res);
		return res;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		System.out.println("sum of 2 numbers");
		Add(a, b);
		
		int c = sc.nextInt();
		int d = sc.nextInt();
		int e = sc.nextInt();
		System.out.println("sum of 3 numbers");
		Add(c, d, e);
		
		
		double f = sc.nextInt();
		double g = sc.nextInt();
		System.out.println("sum of 2 decimals");
		Add(f, g);
		
		
		
		
		

	}

}
