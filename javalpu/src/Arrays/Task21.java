package Arrays;

public class Task21 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {1,2,3,4,5,6};
		int k = 0;
		int[] result = new int[a.length];
		for(int i = 0; i  < a.length; i++) {
			if(a[i] % 2 == 0) {
				result[k++] = a[i];
			}
		}
		for(int i = 0; i  < a.length; i++) {
			
			if(a[i] % 2 != 0) {
				result[k++] = a[i];
			}
		}
		for(int x : result) {
			System.out.println(x);
		}

	}

}
