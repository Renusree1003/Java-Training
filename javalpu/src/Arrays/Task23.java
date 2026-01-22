package Arrays;

public class Task23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {100,120, 79, 80};
		int  max = a[0];
		for(int i = 0; i < a.length;i++) {
			if(a[i] > max) {
				max = a[i];
			}
		}
		System.out.println(max);

	}

}
