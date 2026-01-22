package Loops;
import java.util.Scanner;
public class Task8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int temp = sc.nextInt();
		while(temp <= 100) {
			System.out.println(temp + " Safe");
			temp++;
		}
		System.out.println(temp + " crosses the limit");
		

	}

}
