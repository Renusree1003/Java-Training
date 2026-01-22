package DecisionMaking;
import java.util.Scanner;
public class task16 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		if(s.equals("Admin")) {
			System.out.println("Check password");
		} else if(s.equals("Manager")) {
			System.out.println("Check password");
		} else if(s.equals("User")) {
			System.out.println("Check password");
		} else {
			System.out.println("Invalid role");
		}
		
		

	}

}
