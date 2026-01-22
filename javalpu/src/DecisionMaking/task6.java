package DecisionMaking;
import java.util.Scanner;
public class task6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		if (n > 10 && n < 20) {
			System.out.println("n is between 10 and 20");
		}
		else {
			System.out.println("number is not between 10 and 20");
		}

	}

}
