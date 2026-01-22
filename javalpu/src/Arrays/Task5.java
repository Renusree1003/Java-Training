package Arrays;

public class Task5 {
//find largest element
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {10, 20,30};
		int max = a[0];
		for(int i = 0; i < a.length; i++) {
			if(a[i] > max) {
				max= a[i];
			}
		}
		System.out.println(max + "is the largest");

	}

}
