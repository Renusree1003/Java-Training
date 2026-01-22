package polymorphism;
//method overriding 
public class Calci1 extends Calci{
	public void add() {
		System.out.println(90+70);
	}
	public static void main(String[] args) {
		Calci c = new Calci1 ();
		c.add();
	}

}
