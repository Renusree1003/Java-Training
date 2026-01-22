package DecisionMaking;
import java.util.Scanner;
public class task11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		String s = sc.nextLine();
		
		if(s.length() < 6) {
			System.out.println("weak password");
		}
		else if (s.length() > 6 && s.length() < 9) {
			System.out.println("medium password");
		}
		else {
			System.out.println("strong password");
		}

	}

}
