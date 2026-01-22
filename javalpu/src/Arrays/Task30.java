package Arrays;

public class Task30 {
//move all the zeros to end
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {1,0, 3, 0, 6};
		int k=0;
		for(int i = 0; i < a.length; i++) {
			if(a[i] != 0) {
				a[k] = a[i];
				k++;
			}
		}
		while(k < a.length) {
			a[k] = 0;
			k++;
			
		}
		for(int x : a)
		System.out.println(x);
		

	}

}
