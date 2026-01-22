package Loops;
import java.util.Scanner;
public class Task9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int correctP = 1234;
		int pin = 0;
		while (pin != correctP) {
			pin = sc.nextInt();
			
			if(pin != correctP) {
				System.out.println("Incorrect pin");
			}
		}
		System.out.println("valid pin");

	}

}
