package Numberprogramming;
import java.util.Scanner;
public class SpyNumbe {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int sum = 0;
		int product = 1;
		while(n != 0) {
			int digit = n % 10;
			sum += digit;
			product *= digit;
			n /= 10;
		}
		if(sum == product) {
			System.out.println("spy number");
		}else {
			System.out.println("not spy number");
		}
	}
}
