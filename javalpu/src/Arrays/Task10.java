package Arrays;

public class Task10 {
//sum of even elements and odd elements
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {1, 2, 3, 4, 5, 6};
		int  sume = 0;
		int sumo = 0;
		for(int i = 0; i < a.length; i++) {
			if(a[i] % 2 == 0) {
				sume += a[i];
			} else { 
				sumo += a[i];
			}
		}
		System.out.println("sum of even numbers " + sume);
		System.out.println("sum of odd numbers " + sumo);

	}

}
