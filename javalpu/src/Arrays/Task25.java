package Arrays;

public class Task25 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {45, 90, 23, 30, 35};
		int count = 0;
		for(int i = 0; i < a.length; i++) {
			if(a[i] >= 35) {
				count++;
			}
		}
		System.out.println(count);

	}

}
