package polymorphism;
//variable shadowing using non static variables
public class Example1 {
	int a =40;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 90;
		Example1 e = new Example1();
		System.out.println(a); //90
		System.out.println(e.a); //40

	}

}