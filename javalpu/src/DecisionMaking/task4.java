package DecisionMaking;
import java.util.Scanner;
public class task4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		if (n % 3 == 0 && n % 5 == 0) {
			System.out.println("N is divisible by 3 and 5");
		}
		else {
			System.out.println("not divisible");
		}

	}

}
