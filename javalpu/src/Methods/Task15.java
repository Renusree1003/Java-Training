package Methods;
import java.util.Scanner;
public class Task15 {
	static void square(int n) {
		System.out.println("square of " + n + " : " + n*n);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n =sc.nextInt();
		square(n);

	}

}
