package DecisionMaking;
import java.util.Scanner;
public class task8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int balance = sc.nextInt();
		int amount = sc.nextInt();
		
		if (balance >= amount) {
			if (amount % 100 == 0) {
				System.out.println("you can withdraw");
			}
			else {
				System.out.println("not possible");
			}
			
		}
		else {
			System.out.println("cannot possible");
		}

	}

}
