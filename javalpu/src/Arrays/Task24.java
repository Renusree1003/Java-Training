package Arrays;

public class Task24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a= {10000, 200000, 40000, 5000};
		int max = a[0];
		for(int i = 0; i < a.length; i++) {
			if(a[i] > max) {
				max = a[i];
			}
		}
		System.out.println(max);

	}

}
