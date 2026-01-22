package Methods;
import java.util.Scanner;
public class Task13 {
	static void age(int n) {
		if(n >= 18) {
			System.out.println("eligible to vote");
		} else {
			System.out.println("not eligible");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your age");
		int n = sc.nextInt();
		age(n);

	}

}
