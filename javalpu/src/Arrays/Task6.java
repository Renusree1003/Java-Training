package Arrays;

public class Task6 {
//find smallest element
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {10, 9,30};
		int min = a[0];
		for (int i = 0; i < a.length; i++) {
			if(a[0] > a[i]) {
				min = a[i];
				
			}
		}
		System.out.println(min + "is the smallest");

	}

}
