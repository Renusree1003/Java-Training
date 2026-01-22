package oopFundamentals;

public class Bookk {
	static int count;
	String title;
	Bookk(String title){
		this.title=title;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(count);
		Bookk b1 = new Bookk("abc");
		b1.count = 5; 
		System.out.println(b1.count);
		System.out.println(b1.title);

	}

} 
