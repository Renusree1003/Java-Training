package Arrays;
import java.util.Scanner;
public class Task13 {
//check whether a given element exists in an array
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {1, 2, 3, 4};
		Scanner sc  = new Scanner(System.in);
		int e = sc.nextInt();
		boolean found = false;
		
		for(int i = 0; i < a.length; i++) {
			if(a[i] == e) {
				found = true;
				break;
			} 	
		}
		if(found) {
			System.out.println("element exists");
		} else {
			System.out.println("not exists");
		}
	}

}
