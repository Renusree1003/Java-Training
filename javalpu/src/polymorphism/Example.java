package polymorphism;
//variable shadowing without is-A relation---> using static variable
public class Example {
	static int a = 10;
	public static void main(String[] args) {
		 int a = 30;
		System.out.println(a); //30
		System.out.println(Example.a);//10
	}

}
