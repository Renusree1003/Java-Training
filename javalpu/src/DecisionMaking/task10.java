package DecisionMaking;
import java.util.Scanner;
public class task10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int att = sc.nextInt();
		if (att < 60) {
			System.out.println("heavy fine");
		}
		else if(att > 60 && att < 74) {
			System.out.println("light fine");
		} else {
			System.out.println("no fine");
		}

	}

}
