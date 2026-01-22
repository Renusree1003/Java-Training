package Methods;
import java.util.Scanner;
public class Task7 {
	static double amount(int bal, int withdrawal) {
		double updatedBalance = bal;
		if(bal >= withdrawal) {
			updatedBalance = bal - withdrawal;
		} else {
			System.out.println("insufficiennt amount");
		}
		return updatedBalance;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter balance");
		int bal = sc.nextInt();
		System.out.println("withdrawal amount");
		int withdrawal = sc.nextInt();
		
		double updatedBalance = amount(bal, withdrawal);
		System.out.println("updated balance" + updatedBalance);

	}

}
