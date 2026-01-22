package Arrays;

public class Task12 {
//avg of array elements
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {1, 2, 3, 4};
		double sum = 0;
		double avg = 0;
		for(int i = 0; i < a.length; i++) {
			sum += a[i];
			avg = sum/a.length;
			
		}
		System.out.println(avg);

	}

}
