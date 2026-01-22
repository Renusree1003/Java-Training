package Arrays;

public class Task9 {
	//elements at odd index
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {1, 2, 3, 4, 5};
		for(int i = 0; i < a.length; i++) {
			if(i % 2 != 0) {
				System.out.println(a[i]);
			}
		}
		

	}

}
