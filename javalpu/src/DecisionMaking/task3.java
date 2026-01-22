package DecisionMaking;
import java.util.Scanner;
public class task3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		if(n > 0) {
			System.out.println("n is positive");
		}
		else if(n < 0){
			System.out.println("n is negative");
		}
		else {
			System.out.println("n is zero");
		}
		

	}

}
