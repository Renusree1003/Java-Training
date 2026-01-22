package Arrays;
import java.util.Scanner;
public class Task27 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new  Scanner(System.in);
		int[] a = new int[5];
		double sum = 0;
		double avg = 0;
		for(int i = 0; i < a.length; i++) {
			
			a[i]= sc.nextInt();
			sum += a[i];
			avg = sum/a.length;
		}
			if(avg >= 60) {
				System.out.println("A grade");
			} else if(avg >= 50 && avg <= 60) {
				System.out.println("B grade");
			} else {
				System.out.println("fail");
			
		
		}

	}

}
