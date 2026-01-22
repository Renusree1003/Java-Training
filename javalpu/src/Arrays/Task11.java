package Arrays;

public class Task11 {
//replace negative numbers with 0
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {1, 2, 3,-1,-2};
		for(int i = 0; i < a.length; i++) {
			if(a[i] <0) {
				a[i] = 0;
			}
			System.out.println(a[i]);
		}
		

	}

}
