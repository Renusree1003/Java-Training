package Arrays;

public class Task20 {
//rotate to right
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {3,4,5,6,7};
		int l = a[a.length-1];
		for(int i = a.length-1; i >0; i--) {
			a[i] = a[i-1];
		}
		a[0] = l;
		for(int x : a) {
			System.out.println(x);
		}
		

	}

}
