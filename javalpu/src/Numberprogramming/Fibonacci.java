package Numberprogramming;
import java.util.Scanner;
public class Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int st = sc.nextInt();
		int end = sc.nextInt();
		int a = 0;
		int b = 1;
		while(a <= end) {
			if(a >= st) {
				System.out.println(a);
			}
			int c = a + b;
			a = b;
			b = c;
		}
	}

}
