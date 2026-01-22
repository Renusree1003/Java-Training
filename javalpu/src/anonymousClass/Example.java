package anonymousClass;
//to add the numbers and to print the even numbers between the given range
public class Example {
	public static void main(String[] args) {
		Calci c = new Calci() {
			public int add(int a, int b) {
				return a + b;
			}
			
			public void even(int start, int end) {
				System.out.println("even numbers: ");
				for(int i = start; i <= end; i++) {
					if(i % 2 == 0) {
						System.out.println(i);
					}
				}
			}
		};
		
		System.out.println(c.add(7, 9));
		c.even(10, 20);
		
	}

}

interface Calci{
	int add(int a, int b);
	void even(int start, int end);
}
