package Numberprogramming;
import java.util.Scanner;
public class SumOfFactorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		long fact = 1;
		long sum = 0;
		for(int i = 1; i <= n; i++) {
			fact = fact * i;
			sum = sum + fact;
		}
		System.out.println(sum);

	}

}
