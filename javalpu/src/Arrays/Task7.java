package Arrays;

public class Task7 {
//count even and odd numbers
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {1, 2, 3,4, 5, 6, 7, 8, 9};
		int counte = 0;
		int counto = 0;
		for (int i = 0; i < a.length; i++) {
			if(a[i] % 2 == 0) {
				counte++;
				
			} else {
				counto++;
				
			}
		}
		System.out.println("no of even numbers are " + counte);
		System.out.println("no of oddd numbers are " + counto);

	}

}
