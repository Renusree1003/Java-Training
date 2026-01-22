package Numberprogramming;
import java.util.Scanner;
public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		//int original = n;
		int reverse = 0;
		while(n != 0) {
			int digit = n % 10;
			reverse = reverse * 10 + digit;
			n = n / 10;
			
		} if(n == reverse) {
			System.out.println("number is palindrome");
		} else {
			System.out.println("not palindrome");
		}
		

	}

}
