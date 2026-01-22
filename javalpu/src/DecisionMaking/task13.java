package DecisionMaking;
import java.util.Scanner;
public class task13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int marks = sc.nextInt();
		boolean sportsquota = sc.nextBoolean();
				
		
		if(marks >= 90 && sportsquota) {
			System.out.println("Tier - 1 seat");
		} else if (marks >= 90) {
			System.out.println("Tier - 2 seat");
		} else if (marks >= 75) {
			System.out.println("Tier - 3 seat");
		} else {
			System.out.println("rejected");
		}

	}

}
