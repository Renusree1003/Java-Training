package Arrays;
import java.util.Scanner;
public class Task18 {
//find the index of a given element
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {1, 4, 5, 3,7};
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for(int i = 0; i < a.length; i++) {
			if(a[i] == n) {
				System.out.println(i);
			}
		}
		

	}

}
