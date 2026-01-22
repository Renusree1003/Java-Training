package DecisionMaking;
import java.util.Scanner;
public class task17 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int a = sc.nextInt();
		int b = sc.nextInt();
		sc.nextLine();
		String s = sc.nextLine();
		switch(s) {
		
		case "Add":{
			System.out.println(a + b);
			break;
		}
		case "Subtract" :{
			System.out.println(a - b);
			break;
			
		}
		case "Multiply" :{
			System.out.println(a * b);
			break;
		}
		case "Divide" :{
			System.out.println(a / b);
			break;
		}
		default :{
			
		}
			
	}
	}

}
