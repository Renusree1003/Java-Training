package Methods;
import java.util.Scanner;
public class Task9 {
	
	static void marks(int a, int b, int c) {
		int total = a + b + c;
		if(total >= 90) {
			System.out.println("A grade");
		} else if (total >= 80) {
			System.out.println("B grade");
		} else if (total >= 70) {
			System.out.println("C grade");
		} else {
			System.out.println("Failed");
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter marks");
		
		System.out.println("marks in sub 1");
		int a = sc.nextInt();
		
		System.out.println("marks in sub 2");
		int b = sc.nextInt();
		System.out.println("marks in sub 3");
		int c = sc.nextInt();
		marks(a, b, c);

	}

}
