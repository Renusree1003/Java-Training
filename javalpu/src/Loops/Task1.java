package Loops;
import java.util.Scanner;
public class Task1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int sum = 0;
		
		for (int i = 1; i <= 10; i++) {
			sum = sum + n;
			System.out.println(n + "*" + i + "=" +  sum);
		}

	}

}
