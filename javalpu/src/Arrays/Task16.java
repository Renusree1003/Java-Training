package Arrays;

public class Task16 {
//sort an array in ascending order
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {2,4,1,5,7,3};
		for(int i = 0; i < a.length - 1; i++) {
			for(int j = i+1; j < a.length; j++) {
				if(a[i] > a[j]) {
					int temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
				}
			}
		for(int x : a) {
			System.out.println(x);
			
		}
		
	}

}
