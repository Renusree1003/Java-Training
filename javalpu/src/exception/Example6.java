package exception;
import java.util.Scanner;
public class Example6 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = 0;
		int b = 0;
		
		System.out.println("enter first number");
		a = sc.nextInt();
		
		while(true) {
			try {
				System.out.println("enter second number");
				b = sc.nextInt();
				if(b == 0) {
					throw new Exception("second number cannot be zero");
				}
					break;
			}
				catch(Exception e) {
					System.out.println("enter again");
				}
			}
		System.out.println("first number:" + a);
		System.out.println("second number:" + b);
		}
		
	

}
