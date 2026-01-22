package Methods;
import java.util.Scanner;
public class Task6 {
	
	static void salary(int s) {
		System.out.println(s);
	}
	static void salary(int s, int bonus) {
		System.out.println(s + bonus);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("basic");
		int s = sc.nextInt();
		salary(s);
		
		System.out.println("enter bonus");
		System.out.println(s);
		int bonus = sc.nextInt();
		salary(s, bonus);

	}

}
