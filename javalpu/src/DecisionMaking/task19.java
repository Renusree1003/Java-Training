package DecisionMaking;
import java.util.Scanner;
public class task19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int speed = sc.nextInt();
		if (speed > 120) {
			System.out.println("License cancelled");
		} else if (speed >= 90 && speed <= 120) {
			System.out.println("Heavy fine");
		} else if (speed >= 60 && speed <= 89) {
			System.out.println("Normal fine");
		} else {
			System.out.println("No fine");
		}

	}

}
