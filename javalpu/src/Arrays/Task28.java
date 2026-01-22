package Arrays;

public class Task28 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] bus1 = {1,2,3,4};
		int[] bus2 = {8,9,7,6};
		int[] merge = new int[bus1.length + bus2.length];
		int k = 0;
		for(int i = 0; i < bus1.length; i++) {
			merge[k++] = bus1[i];
		}
		for(int i = 0; i < bus2.length; i++) {
			merge[k++] = bus2[i];
		}
		for(int x : merge) {
			System.out.println(x);
		}

	}

}
