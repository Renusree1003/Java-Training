package DecisionMaking;
import java.util.Scanner;
public class task12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int age = sc.nextInt();
		if(age < 12) {
			System.out.println("100rs");
		}
		else if(age > 12 && age < 60) {
			System.out.println("200rs");
		} else {
			System.out.println("150rs");
		}
	}

}
