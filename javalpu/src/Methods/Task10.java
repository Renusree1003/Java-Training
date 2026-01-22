package Methods;
import java.util.Scanner;
public class Task10 {
	static void number(int n) {
		if (n % 2 == 0) {
			System.out.println("Even number");
		} else {
			System.out.println("odd number");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		
		number(n);

	}

}
