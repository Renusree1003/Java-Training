package Arrays;
import java.util.Scanner;
public class Task22 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {01, 02, 03};
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		boolean b = false;
		for(int i = 0; i < a.length; i++) {
			if(a[i] == n) {
				b = true;
				break;
			} 			
		}
		if (b) {
			System.out.println("book exists");
			
		} else {
			System.out.println("not exists");
		}
		


	}

}
