package Methods;
import java.util.Scanner;
public class Task12 {
	static void max(int a, int b) {
		if(a > b) {
			System.out.println("a is max");
		} else {
			System.out.println("b is max");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter two numbers");
		int a = sc.nextInt();
		int b = sc.nextInt();
		max(a, b);

	}

}
