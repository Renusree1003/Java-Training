package Numberprogramming;
import java.util.Scanner;
public class CompositeRange {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		for(int n = a; n <= b; n++) {
			if(n > 1) {
				int count = 0;
				
				for(int i = 1; i <= n; i++) {
					if(n % i == 0) {
						count++;
					}
				}
				if(count > 2) {
					System.out.println(n);
				}
			}
		}

	}

}
