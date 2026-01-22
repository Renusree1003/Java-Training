package DecisionMaking;
import java.util.Scanner;
public class pra {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String a = sc.nextLine();
		
		switch(a) {
			case "Monday" : {
				System.out.println ("dosa");
				break;
				}
			
			case "Tuesday" : {
				System.out.println("vada");
				break;
			}
			
			
			case "Wednesday" :{
				System.out.println("upma");
				break;
			}
			
		
		case "Thursday" : {
			System.out.println("Idly");
			break;
		}
		
		case "Friday" : {
			System.out.println("poori");
			break;
		}
		
		case "Saturday" : {
			System.out.println("Chapathi");
			break;
		}
		
		case "Sunday" : {
			System.out.println("poha");
		}
			
		}

	}

}
