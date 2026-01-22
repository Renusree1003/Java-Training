package Arrays;

public class Task19 {
//rotate an array left by one position
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {2,3,4,5,6,7};
		int first= a[0];
		for(int i = 0; i < a.length - 1; i++) {
			a[i] = a[i+1];
		}
		a[a.length - 1] = first;
		for(int x : a) {
			System.out.println(x);
		}

	}

}
