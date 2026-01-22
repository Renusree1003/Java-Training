package nonPrimitiveTypeCasting;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog d = new Dog();
		Animal a = d;  //upcasted
		
		if(a instanceof Cat) {
			Cat c = (Cat)a;
			c.meow(); 
		} else {
			Dog d1 = (Dog)a; //downcasting
			d1.bark(); 
		}
		

	}

}
 