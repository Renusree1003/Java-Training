package nonPrimitiveTypeCasting;
import java.util.Scanner;
public class Main1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		Uber u;
		switch(n) {
		case 1: {
			u = new Mini(200);
			Mini m1 = (Mini)u;
			System.out.println("User selected mini");
			System.out.println("mini price is: " + m1.price);
			break;  
			
		}  
		case 2: {
		    u = new Sedan(500);
			Sedan s1 = (Sedan)u;
			System.out.println("User selected Sedan");
			System.out.println("sedan price is: " + s1.price);
			break;
			
		}
		case 3: {
			u = new Luxury(2000);
			Luxury l1 = (Luxury)u;
			System.out.println("User selected Luxury");
			System.out.println("luxury price is: " + l1.price);
			
		}
		}

	}

}
