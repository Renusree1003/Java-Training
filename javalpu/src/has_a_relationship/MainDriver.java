package has_a_relationship;

public class MainDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car c = new Car(8);
		
//		c.getEngine().setHp(120);
//		System.out.println(c.getEngine().getHp());
//		
		System.out.println(c.getEngine().getFuel());
		
		System.out.println(c.getTyre()[0].getBrand());
	}

}
