package Numberprogramming;
import java.util.Scanner;
public class Factors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int sum = 0;
		int product = 1;
		for(int i = 1; i <= n; i++) {
			if(n % i == 0) {
				sum += i;
				product *= i;
			}
		}
		System.out.println(sum);
		System.out.println(product);

	}

}
