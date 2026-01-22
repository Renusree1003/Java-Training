package Arrays;
import java.util.Scanner;
public class Task15 {
//count the frequency of a given number
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {1, 2, 3, 3, 3, 3};
		Scanner sc = new Scanner(System.in);
		int n =sc.nextInt();
		int count = 0;
		for(int i = 0; i < a.length; i++) {
			if(a[i] == n) {
				count++;
			}
		}
		System.out.println(count);

	}

}
