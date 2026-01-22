package DecisionMaking;
import java.util.Scanner;
public class task9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int marks = sc.nextInt();
		int income = sc.nextInt();
		
		if (marks >= 85 && income <= 300000) {
			System.out.println("eligible");
		}
		else {
			System.out.println("not eligible");
		}

	}

}
