package Methods;
import java.util.Scanner;
public class Task14 {
	static void table(int n) {
		int sum = 0;
		for(int i= 1; i <= 10; i++) {
			sum = sum + n;
			System.out.println(n + "*" + i + "=" + sum);
		}
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		table(n);
		

	}

}
